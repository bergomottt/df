package com.example.smoke;
import net.minecraft.*;
class ClientMenu extends class_437 {
 net.minecraft.class_327 font(){return null;} boolean wasL,wasR,click,rclick,down; String dragging; int mx,my;
 static int selected; void rotate(long w,int x,int y,boolean o){} static boolean hasToggle(int i){return true;} static boolean enabled(int i){return true;} static void flip(int i){}
 void settings(class_332 c,int x,int y){} boolean check(class_332 c,int x,int y,String s,boolean v){return v;} boolean over(int x,int y,int w,int h){return false;}
}
class Ui { static void density(class_332 c,float f){} static void window(class_332 c,float a,float b,float d,float e){} static void card(class_332 c,float a,float b,float d,float e){} static void box(class_332 c,float a,float b,float d,float e,float r,int x,int y,int z){} static void button(class_332 c,float a,float b,float d,float e,boolean on){} static void toggle(class_332 c,int x,int y,boolean on){} }
class Extra { static void image(class_332 c,String n,float x,float y,float s,int a,int b,int d,int e,int f,int g){} public static void text(class_332 c,class_327 f,String s,int x,int y,int col,boolean sh){} public static void centered(class_332 c,class_327 f,String s,int x,int y,int col){} public static void draw(class_332 c,int w,int h,boolean k){} }
class JumpCircles { static float spin,twist; }
class SmokeClient { public static float burned; }
