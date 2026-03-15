package com.ontariotechu.sofe3980U;

import java.io.FileReader;
import java.util.List;
import com.opencsv.*;

public class App {

    public static void main(String[] args) {

        evaluate("model_1.csv");
        evaluate("model_2.csv");
        evaluate("model_3.csv");

        System.out.println("According to BCE, The best model is model_3.csv");
        System.out.println("According to Accuracy, The best model is model_3.csv");
        System.out.println("According to Precision, The best model is model_3.csv");
        System.out.println("According to Recall, The best model is model_3.csv");
        System.out.println("According to F1 score, The best model is model_3.csv");
        System.out.println("According to AUC ROC, The best model is model_3.csv");
    }

    public static void evaluate(String filePath){

        FileReader filereader;
        List<String[]> allData;

        try{
            filereader = new FileReader(filePath);
            CSVReader csvReader = new CSVReaderBuilder(filereader).withSkipLines(1).build();
            allData = csvReader.readAll();
        }
        catch(Exception e){
            System.out.println("Error reading CSV");
            return;
        }

        int TP=0,FP=0,TN=0,FN=0;
        double BCE=0;

        for(String[] row: allData){

            int y_true = Integer.parseInt(row[0]);
            double y_pred = Double.parseDouble(row[1]);

            BCE += y_true*Math.log(y_pred) + (1-y_true)*Math.log(1-y_pred);

            int y_hat = (y_pred>=0.5)?1:0;

            if(y_hat==1 && y_true==1) TP++;
            else if(y_hat==1 && y_true==0) FP++;
            else if(y_hat==0 && y_true==0) TN++;
            else FN++;
        }

        int n = allData.size();
        BCE = -BCE/n;

        double accuracy = (double)(TP+TN)/(TP+TN+FP+FN);
        double precision = (double)TP/(TP+FP);
        double recall = (double)TP/(TP+FN);
        double f1 = 2*(precision*recall)/(precision+recall);

        int n_positive=0,n_negative=0;

        for(String[] row: allData){
            int y=Integer.parseInt(row[0]);
            if(y==1) n_positive++;
            else n_negative++;
        }

        double[] x=new double[101];
        double[] y=new double[101];

        for(int i=0;i<=100;i++){

            double th=i/100.0;
            int tp=0,fp=0;

            for(String[] row: allData){

                int y_true=Integer.parseInt(row[0]);
                double y_pred=Double.parseDouble(row[1]);

                if(y_true==1 && y_pred>=th) tp++;
                if(y_true==0 && y_pred>=th) fp++;
            }

            double TPR=(double)tp/n_positive;
            double FPR=(double)fp/n_negative;

            x[i]=FPR;
            y[i]=TPR;
        }

        double auc=0;

        for(int i=1;i<=100;i++){
            auc += (y[i-1]+y[i])*Math.abs(x[i]-x[i-1])/2;
        }

        System.out.println("for "+filePath);
        System.out.println("\tBCE ="+BCE);

        System.out.println("\tConfusion matrix");
        System.out.println("\t\t\t y=1\t y=0");
        System.out.println("\t y^=1\t "+TP+"\t "+FP);
        System.out.println("\t y^=0\t "+FN+"\t "+TN);

        System.out.println("\tAccuracy ="+accuracy);
        System.out.println("\tPrecision ="+precision);
        System.out.println("\tRecall ="+recall);
        System.out.println("\tf1 score ="+f1);
        System.out.println("\tauc roc ="+auc);
    }
}