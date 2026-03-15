package com.ontariotechu.sofe3980U;

import java.io.FileReader;
import java.util.List;
import com.opencsv.*;

public class App
{
    public static void main(String[] args)
    {
        double[] model1 = evaluateModel("model_1.csv");
        double[] model2 = evaluateModel("model_2.csv");
        double[] model3 = evaluateModel("model_3.csv");

        System.out.println("for model_1.csv");
        System.out.println("\tMSE =" + model1[0]);
        System.out.println("\tMAE =" + model1[1]);
        System.out.println("\tMARE =" + model1[2]);

        System.out.println("for model_2.csv");
        System.out.println("\tMSE =" + model2[0]);
        System.out.println("\tMAE =" + model2[1]);
        System.out.println("\tMARE =" + model2[2]);

        System.out.println("for model_3.csv");
        System.out.println("\tMSE =" + model3[0]);
        System.out.println("\tMAE =" + model3[1]);
        System.out.println("\tMARE =" + model3[2]);

        // Determine best model
        String[] models = {"model_1.csv","model_2.csv","model_3.csv"};

        double[] mse = {model1[0], model2[0], model3[0]};
        double[] mae = {model1[1], model2[1], model3[1]};
        double[] mare = {model1[2], model2[2], model3[2]};

        System.out.println("According to MSE, The best model is " + models[minIndex(mse)]);
        System.out.println("According to MAE, The best model is " + models[minIndex(mae)]);
        System.out.println("According to MARE, The best model is " + models[minIndex(mare)]);
    }

    public static double[] evaluateModel(String filePath)
    {
        FileReader filereader;
        List<String[]> allData;

        try{
            filereader = new FileReader(filePath);
            CSVReader csvReader = new CSVReaderBuilder(filereader).withSkipLines(1).build();
            allData = csvReader.readAll();
        }
        catch(Exception e){
            System.out.println("Error reading the CSV file");
            return new double[]{0,0,0};
        }

        double mse = 0;
        double mae = 0;
        double mare = 0;
        double epsilon = 1e-7;

        int n = allData.size();

        for(String[] row : allData){

            double y_true = Double.parseDouble(row[0]);
            double y_predicted = Double.parseDouble(row[1]);

            double error = y_true - y_predicted;

            mse += Math.pow(error,2);
            mae += Math.abs(error);
            mare += Math.abs(error)/(Math.abs(y_true)+epsilon);
        }

        mse /= n;
        mae /= n;
        mare /= n;

        return new double[]{mse, mae, mare};
    }

    public static int minIndex(double[] arr)
    {
        int index = 0;
        for(int i=1;i<arr.length;i++){
            if(arr[i] < arr[index]){
                index = i;
            }
        }
        return index;
    }
}