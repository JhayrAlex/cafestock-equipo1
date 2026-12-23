package cafestock.servicio;

public class CalculadoraReposicion {
    public String validarDias(int dias) {
        if (dias < 1 || dias > 30) {
            return "Ingrese un número de días entre 1 y 30.";
        }
        return null;
    }

    public int unidadesAPedir(int vendidasEn7Dias, int diasHastaPedido, int stock) {
        return Math.max(0, (int) (vendidasEn7Dias / 7.0 * diasHastaPedido - stock));
    }
}
