package com.example;

import java.util.Arrays;

public class Test {
    public static void main(String[] args) {
        E1();
    }

    public static void a(){
        double []t2 = {13.80,13.75,13.57,12.22,12.00,12.28,10.18,10.21,10.22,9.079,9.001,8.978,8.257,8.150,8.328,7.616,7.591,7.502};
        double []t1 = {21.02,21.07,20.51,19.04,19.03,19.96,16.37,16.10,16.39,14.60,14.24,14.13,13.07,12.96,13.36,12.03,11.89,11.82};
        double []a = new double[18];
        for (int i = 0; i < t1.length; i++) {
            double v1 = (10*0.001)/(t1[i]*0.001);
            double v2 = (10*0.001)/(t2[i]*0.001);
            a[i] = (((v1*v1) - (v2*v2))/(2*(0.397)));
        }
        System.out.println(Arrays.toString(a));
    }

    public static void X(){
        double M = 175.73;
        double mp = 5.98;
        double g = 9.7883;
        double []m = new double[6];
        double []a = {-0.38,-0.52,-0.74,-0.93,-1.12,-1.31};
        double []x = new double[6];
        for (int i = 0; i < m.length; i++) {
            m[i] = 2.98 + (i+1)*5;
        }
        for (int i = 0; i < x.length; i++) {
            double d2 = Math.pow((M*M)+(m[i]-((g/a[i]))*(m[i]+mp)),2.0);
            x[i] = Math.pow(Math.pow(M,2.0)+d2,1.0/22);
        }
        System.out.println(Arrays.toString(x));
    }

    public static void Y(){
        double M = 175.73;
        double g = 9.7883;
        double []a = {-0.38,-0.52,-0.74,-0.93,-1.12,-1.31};
        double []m = new double[6];
        for (int i = 0; i < m.length; i++) {
            m[i] = 2.98 + (i+1)*5;
        }
        System.out.println(Arrays.toString(m));
        double []y = new double[6];
        for (int i = 0; i < y.length; i++) {
            y[i] = ((g/a[i])-1)*m[i] - M;
        }
        System.out.println(Arrays.toString(y));

    }

    public static void E1(){
        double []t2 = {13.80,13.75,13.57,12.22,12.00,12.28,10.18,10.21,10.22,9.079,9.001,8.978,8.257,8.150,8.328,7.616,7.591,7.502};
        double []t1 = {21.02,21.07,20.51,19.04,19.03,19.96,16.37,16.10,16.39,14.60,14.24,14.13,13.07,12.96,13.36,12.03,11.89,11.82};
        double M = 175.73;
        double g = 9.7883;
        double []m = {7.98,7.98,7.98,12.98,12.98,12.98,17.98,17.98,17.98,22.98,22.98,22.98,27.98,27.98,27.98,32.98,32.98,32.98};
        double []e1 = new double[18];
        double v1[] = new double[18];
        double v2[] = new double[18];
        double []e2 = new double[18];
        double []e3 = new double[18];
        double s = 0.398;
        for (int i = 0; i < t1.length; i++) {
            v1[i] = (10*0.001)/(t2[i]*0.001);
            v2[i] = (10*0.001)/(t1[i]*0.001);
        }
        for (int i = 0; i < e1.length; i++) {
            e1[i] = (1.0/2)*(M+m[i])*Math.pow(v1[i],2);
            e2[i] = (1.0/2)*(M+m[i])*Math.pow(v2[i],2)+(m[i]*g*(-s));
            e3[i] = (e1[i]-e2[i])/e1[i];
        }
        System.out.println("e1:"+Arrays.toString(e1));
        System.out.println("e2:"+Arrays.toString(e2));
        System.out.println("e3:"+Arrays.toString(e3));

    }



}
