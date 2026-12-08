package com.shpp;

public class App {

    static void main() {

        var config = Reader.getConfig();
        new Validation(config);
        new TableGenerator(config);

    }

}