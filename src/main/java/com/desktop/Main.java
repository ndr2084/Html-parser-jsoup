package com.desktop;
import java.awt.*;
import java.io.IOException;
import java.net.URISyntaxException;
import java.util.List;
import java.util.Map;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {


    public static void main(String[] args) throws IOException, URISyntaxException {

        SecretMessage secretMessage = new SecretMessage();
        List<String> googleDocContent = secretMessage.parseGoogleDocInput("https://docs.google.com/document/d/e/2PACX-1vSvM5gDlNvt7npYHhp_XfsJvuntUhq184By5xO_pA4b_gCWeXb6dM6ZxwN8rE6S4ghUsCj2VKR21oEP/pub");
        Map<Point, String> googleDocContentAsMap = secretMessage.parseIntoCoordinates(googleDocContent);
        secretMessage.printMessage(googleDocContentAsMap);
    }
}