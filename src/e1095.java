import java.io.IOException;


public class e1095 {
    public static void main(String[] args) throws Exception{
        int I=1, J=60;
        for(J=60;J>=0;J-=5){
            System.out.println(String.format("I=%d J=%d", I, J));
            I+=3;
        }
    }
}

