package com.desktop;

import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;

import javax.lang.model.util.Elements;
import java.awt.*;
import java.io.IOException;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class SecretMessage {
    public SecretMessage() throws IOException, URISyntaxException {
    }

    public List<String> parseGoogleDocInput(String url) throws IOException {
        Document doc = Jsoup.connect(url).get();
        String newText = String.valueOf(doc.getElementsByTag("tbody"));
        Pattern pattern = Pattern.compile("<span[^>]*>(.*?)</span>", Pattern.DOTALL);
        Matcher matcher = pattern.matcher(newText);

        List<String> values = new ArrayList<>();
        while (matcher.find()) {
            values.add(matcher.group(1).trim());
        }
        return values;
    }

    public Map<Point, String> parseIntoCoordinates(List<String> values) {
        Map<Point, String> map = new HashMap<>();

        for (int i = 3; i < values.size() - 2; i += 3) {
            int x = Integer.parseInt(values.get(i).trim());
            String ch = values.get(i + 1).trim();
            int y = Integer.parseInt(values.get(i + 2).trim());

            map.put(new Point(x, y), ch);
        }

        return map;
    }

    public void printMessage(Map<Point, String> googleDocContentAsMap) {
        for (Map.Entry<Point, String> entry : googleDocContentAsMap.entrySet()) {
            System.out.println("x=" + entry.getKey().getX() + ", y=" + entry.getKey().getY() + ", char=" + entry.getValue());
        }

        int maxX = googleDocContentAsMap.keySet().stream().mapToInt(p -> (int) p.getX()).max().getAsInt();
        int maxY = googleDocContentAsMap.keySet().stream().mapToInt(p -> (int) p.getY()).max().getAsInt();

        for (int y = 0; y <= maxY; y++) {
            StringBuilder row = new StringBuilder();
            for (int x = 0; x <= maxX; x++) {
                String ch = googleDocContentAsMap.getOrDefault(new Point(x, y), " ");
                row.append(ch);
            }
            System.out.println(row);
        }
    }
}