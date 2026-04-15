package application;

import entities.Lesson;
import entities.Task;
import entities.Video;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Program {

    public static void main(String[] args) {

        try (Scanner sc = new Scanner(System.in)) {
            List<Lesson> list = new ArrayList<>();
            
            System.out.print("Quantas aulas tem o curso? ");
            int n = sc.nextInt();
            System.out.println();

            for (int i = 1; i <= n; i++) {
                System.out.println("Dados da " + i + "a aula:");
                System.out.print("Conteúo ou tarefa (c/t)? ");
                char ch = sc.next().charAt(0);
                System.out.print("Título: ");
                sc.nextLine();
                String title = sc.nextLine();
                if (ch == 'c') {
                    System.out.print("URL do vídeo: ");
                    String url = sc.nextLine();
                    System.out.print("Duração em segundos: ");
                    int durationSeconds = sc.nextInt();
                    list.add(new Video(durationSeconds, url, title));
                } else {
                    System.out.print("Descrião: ");
                    String description = sc.nextLine();
                    System.out.print("Quantidade de questões: ");
                    int questionCount = sc.nextInt();
                    list.add(new Task(description, questionCount, title));
                }
                
                System.out.println();
                
            }
            
            int total = 0;
            
            for (Lesson lesson : list) {
                total += lesson.duration();
            }
            
            System.out.println("DURAÇÃO TOTAL DO CURSO = " + total + " SEGUNDOS");
        }
    }

    public static void showReport( ){

    }

}
