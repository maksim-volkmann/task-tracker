package org.tasktracker;

import java.io.IOException;
import java.nio.file.Path;
import java.nio.file.Files;

public class Main {

    static void main(String[] args) {
        Task task = new Task(91, "firs task");
//        System.out.println(task.jsonFormatString());
        Path jsonFile = Path.of("tasks.json");
//        Path jsonFile = Path.of("nofolder/tasks.json");

        if(!Files.exists(jsonFile)){
            try {
                Files.writeString(jsonFile, "[]");
            } catch(IOException e) {
                System.err.println("Something went wrong: " + e.getClass().getSimpleName());
                System.exit(1);
            }
        }

        System.out.println("Test <1> : After Exit");

        switch(args[0]){
            case "add" -> {
                System.out.println("add command");
                try{
                    String fileContent = Files.readString(jsonFile);
//                    int lastId = 0; // Find, what is the last ID in the json file.
//                    System.out.println(fileContent);
                    if(fileContent.strip().equals("[]")){
                        fileContent = "[" + new Task(1, args[1]).jsonFormatString() + "]";
                        System.out.println("Task added successfully (ID: 1)");
                    }else{
                        final String idKey = "\"id\": ";
                        int lastIdKeyIndex = fileContent.lastIndexOf(idKey);
                        int firstCommaAfterId = fileContent.indexOf(",", lastIdKeyIndex);
                        int nextId = Integer.parseInt(fileContent.substring(lastIdKeyIndex + idKey.length(), firstCommaAfterId)) + 1;
                        fileContent = fileContent.strip();
                        fileContent = fileContent.substring(0, fileContent.length() - 1);
//
                        fileContent = fileContent + "," + new Task(nextId, args[1]).jsonFormatString() + "]";
                        System.out.println("Task added successfully (ID: " + nextId + ")");
                    }
                    Files.writeString(jsonFile, fileContent);
                } catch(IOException e){
                    System.err.println("Something when wrong: " + e.getClass().getSimpleName());
                    System.exit(1);
                }

            }
            case "update" -> System.out.println("update command");
            case "delete" -> System.out.println("delete command");
            default -> System.out.println("Command does not exist!");

        }



    }


}
