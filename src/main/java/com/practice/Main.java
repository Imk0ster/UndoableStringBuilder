package com.practice;

public class Main {
    public static void main(String[] args) {
        UndoableStringBuilder sb = new UndoableStringBuilder();

        sb.append("Hello").append(" ").append("World");
        System.out.println(sb); //Hello World

        sb.reverse();
        System.out.println(sb); //dlroW olleH

        sb.undo();
        System.out.println(sb);//Hello World

        sb.undo();
        System.out.println(sb);//Hello + " "

        sb.undo();
        System.out.println(sb);//Hello

        sb.undo();
        System.out.println(sb + "---");//---
    }
}