package Pattern.Singleton;

public class Singleton{

    private static Singleton obj = new Singleton();
    private Singleton(){}
    public Singleton createInstance(){
        return obj;
    }
}

//public class Singleton{
//
//    private static Singleton obj;
//    private Singleton(){}
//    public Singleton createInstance(){
//        if(obj == null){
//            obj = new Singleton();
//        }
//        return obj;
//    }
//
//}

//public class Singleton {
//
//    private static Singleton obj;
//    private Singleton(){}
//    synchronized public Singleton createInstance(){
//        if(obj == null){
//            obj = new Singleton();
//        }
//        return obj;
//    }
//
//}

//public class Singleton {
//
//    private static Singleton obj;
//    private Singleton(){}
//    public Singleton createInstance(){
//        if(obj == null){
//            synchronized(Singleton.class){
//                if(obj == null){
//                    obj = new Singleton();
//                }
//            }
//        }
//        return obj;
//    }
//
//}

 