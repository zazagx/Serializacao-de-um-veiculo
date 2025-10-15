import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

public class Main {
    public static void main(String[] args) {

        Veiculo veiculo = new Veiculo("Toyota","Corola",2024);
        Gson gson = new GsonBuilder().setPrettyPrinting().create();
        String json = gson.toJson(veiculo);
        System.out.println("Objeto veiculo serializado por JSON: ");
        System.out.println(json);

    }
}
