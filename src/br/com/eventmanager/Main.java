package br.com.eventmanager;

import br.com.eventmanager.controller.EventController;

public class Main {
    public static void main(String[] args) {
        EventController controller = new EventController();
        controller.start();
    }
}