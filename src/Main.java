public class Main {
    // static method to run the java programe
    public static void main(String[] args){
        System.out.println("Pass by reference and pass by value types example:");
        int a = 15, b = 20;
        System.out.println("A and B before call: "+ a+ " "+b);
        // create object of that class
        Test test = new Test();
        test.meth(a, b);
        System.out.println("A and B after after call: "+ a+" "+b);
        // call by reference
        CallByReference callByReference = new CallByReference(15, 20);
        System.out.println("cbr.a and cbr.b before calling: "+callByReference.a+" "+callByReference.b);
        callByReference.meth(callByReference);
        System.out.println("cbr.a and cbr.b after calling: "+callByReference.a+" "+callByReference.b);



    }
}
// call by value
class Test{
    void meth(int i, int j){
        i *= 2;
        j /= 2;
    }
}
//call by reference
class CallByReference {
    int a, b;
    CallByReference(int a, int b){
        this.a = a;
        this.b = b;
    }
    void meth(CallByReference cbr){
        cbr.a *= 2;
        cbr.b /=2;
    }
}
// method overloading
class OverloadDemo{
    void test(){
        System.out.println("Hello overloading");
    }
    void test(int a){
        System.out.println("A: "+a);
    }
}