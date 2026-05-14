package app;

import app.service.TaskService;
import app.service.TaskAnalysis;
import app.ui.ConsoleUI;

public class Main {

    public static void main(String[] args) {

        TaskService service = new TaskService();
        TaskAnalysis analysis = new TaskAnalysis();

        ConsoleUI ui = new ConsoleUI(service, analysis);

        ui.start();
    }
}