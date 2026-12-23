import java.nio.file.*;
import org.objectweb.asm.*;
import org.objectweb.asm.tree.*;
public class Patch implements Opcodes {
  static final String P="com/example/smoke/";
  static ClassNode read(String d,String n) throws Exception { ClassNode c=new ClassNode(); new ClassReader(Files.readAllBytes(Path.of(d,P+n+".class"))).accept(c,0); return c; }
  static void write(String d,ClassNode c) throws Exception { ClassWriter w=new ClassWriter(ClassWriter.COMPUTE_MAXS); c.accept(w); Files.write(Path.of(d,c.name+".class"),w.toByteArray()); }
  static MethodNode m(ClassNode c,String n){ return c.methods.stream().filter(x->x.name.equals(n)).findFirst().get(); }
  static void need(int got,int want,String what){ if(got!=want) throw new IllegalStateException(what+" "+got); }
  public static void main(String[] a) throws Exception {
    String in=a[0], out=a[1];
    ClassNode menu=read(in,"ClientMenu");
    for(FieldNode f:menu.fields) if(!f.name.equals("NAMES")&&!f.name.equals("COLORS")) f.access&=~(ACC_PRIVATE);
    for(MethodNode x:menu.methods) if(java.util.List.of("rotate","hasToggle","enabled","flip","settings","check","over").contains(x.name)) x.access&=~ACC_PRIVATE;
    MethodNode r=m(menu,"method_25394"); r.instructions.clear(); r.tryCatchBlocks.clear(); r.localVariables=null;
    r.visitVarInsn(ALOAD,0); r.visitVarInsn(ALOAD,1); r.visitVarInsn(ILOAD,2); r.visitVarInsn(ILOAD,3);
    r.visitMethodInsn(INVOKESTATIC,P+"Columns","render","(L"+P+"ClientMenu;Lnet/minecraft/class_332;II)V",false); r.visitInsn(RETURN);
    MethodNode g=new MethodNode(0,"font","()Lnet/minecraft/class_327;",null,null);
    g.visitVarInsn(ALOAD,0); g.visitFieldInsn(GETFIELD,P+"ClientMenu","field_22793","Lnet/minecraft/class_327;"); g.visitInsn(ARETURN); menu.methods.add(g);
    write(out,menu);
    ClassNode j=read(in,"JumpCircles"); int n=0;
    for(AbstractInsnNode i:m(j,"state").instructions.toArray()) if(i instanceof FieldInsnNode f && (f.name.equals("spin")||f.name.equals("twist"))){ m(j,"state").instructions.set(i,new MethodInsnNode(INVOKESTATIC,P+"Opts",f.name,"()F",false)); n++; }
    need(n,2,"spin"); write(out,j);
    ClassNode s=read(in,"SmokeClient"); int k=0,l=0; MethodNode t=m(s,"tick");
    for(AbstractInsnNode i:t.instructions.toArray()) if(i instanceof LdcInsnNode d){
      if(d.cst.equals(0.08f)){ t.instructions.set(i,new MethodInsnNode(INVOKESTATIC,P+"Opts","burnStep","()F",false)); k++; }
      else if(d.cst.equals(0.8f)){ d.cst=0.5f; l++; } }
    need(k,1,"burn"); need(l,1,"limit"); write(out,s);
  }
}
