package org.example;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

public class Main {
    final static double INF = Double.POSITIVE_INFINITY;

    public static void main(String[] args) {
        String[] vertices = {"A", "B", "C", "D", "E", "F"};
        double[][] graph = {
                //     A   B    C    D    E    F
                /*A*/{0, INF, INF, INF, INF, 25},
                /*B*/{35, 0, 45, INF, 50, INF},
                /*C*/{INF, INF, 0, INF, 40, INF},
                /*D*/{INF, 10, INF, 0, 70, INF},
                /*E*/{INF, 50, 40, 70, 0, 25},
                /*F*/{25, INF, INF, INF, 25, 0}
        };

        System.out.println("L1 = ");
        printMatrix(graph);
        System.out.println("Matrix method");
        double[][] graphNew = matrixMethod(graph);
        String[][] graphFloyd = floydMatrix(graph, graphNew, vertices);
    }

    private static double[][] matrixMethod(double[][] originalGraph) {
        double[][] l = copyMatrix(originalGraph); //Передаем исходный граф L1
        double[][] lPrev = new double[6][6];
        List<Double> min = new ArrayList<>();
        double element = 0;
        int index = 2;
        while (true) {
            for (int i = 0; i < 6; i++) {
                for (int j = 0; j < 6; j++) {
                    for (int k = 0; k < 6; k++) {
                        element = l[i][k] + l[k][j];
                        //                    System.out.println(k+"Element ["+i+"]["+k+"]" +"["+k+"]["+j+"] = "+element);
                        min.add(element);
                    }
                    Optional<Double> minElement = min.stream()
                            .min(Double::compare);
                    //                System.out.print(i+""+j+" = ");
                    //                minElement.ifPresentOrElse(System.out::println, () -> System.out.println("Exception"));
                    if (minElement.isPresent()) {
                        l[i][j] = minElement.get();
                    }
                    min.clear();
                }
            }
            System.out.println("L"+(index) + " = ");
            printMatrix(l);

            if (Arrays.deepEquals(l, lPrev)) {
                System.out.println("L"+index+" = L"+(index-1));
                return l;
            }
            lPrev = copyMatrix(l);
            index++;
        }
    }

    public static double[][] copyMatrix(double[][] src) {
        int n = src.length;
        double[][] dest = new double[n][n];
        for (int i = 0; i < n; i++) {
            dest[i] = Arrays.copyOf(src[i], n);
        }
        return dest;
    }

    public static void printMatrix(double[][] src){
        for (int i = 0; i < 6; i++) {
            for (int j = 0; j < 6; j++) {
                if (src[i][j] == INF) {
                    System.out.print("INF ");
                } else {
                    System.out.print((int) src[i][j] + "  ");
                }
            }
            System.out.println();
        }
    }
    private static String[][] floydMatrix(double[][] L1, double[][] D, String[] vertices) {
        int n = L1.length;
        String[][] Gletters = new String[n][n];
        // диагональ у L1 делаем INF
        for (int i = 0; i < n; i++) {
            L1[i][i] = INF;
        }
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                if (i == j) {
                    Gletters[i][j] = "-"; // диагональ
                    continue;
                }
                double minVal = INF;
                int minK = -1;
                for (int k = 0; k < n; k++) {
                    double val = L1[i][k] + D[k][j];
                    if (val < minVal) {
                        minVal = val;
                        minK = k;
                    }
                }
                // сохраняем букву вершины K
                if (minK != -1) {
                    Gletters[i][j] = vertices[minK];
                } else {
                    Gletters[i][j] = " ";
                }
            }
        }
        // печать матрицы
        System.out.print("\t");
        System.out.println();
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                System.out.print(Gletters[i][j] + "\t");
            }
            System.out.println();
        }
        return Gletters;
    }
}