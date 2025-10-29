import java.lang.reflect.Method;
import java.util.List;

public class Reflection {

    public static void main(String[] args) throws Exception {

        Class<?> clazz = Class.forName("java.util.ArrayList");
        List<Object> lista = (List<Object>) clazz.getDeclaredConstructor().newInstance();

        Method metodoAdd = clazz.getMethod("add", Object.class);
        metodoAdd.invoke(lista, "TV");
        metodoAdd.invoke(lista, "Notebook");
        metodoAdd.invoke(lista, "Celular");
        metodoAdd.invoke(lista, 123);
        metodoAdd.invoke(lista, true);

        Method metodoSize = clazz.getMethod("size");
        Method metodoGet = clazz.getMethod("get", int.class);

        int tamanho = (int) metodoSize.invoke(lista);
        System.out.println("Tamanho da lista: " + tamanho);

        System.out.println("Conteúdo da lista:");
        for (int i = 0; i < tamanho; i++) {
            Object valor = metodoGet.invoke(lista, i);
            System.out.println("- " + valor);
        }
    }
}
