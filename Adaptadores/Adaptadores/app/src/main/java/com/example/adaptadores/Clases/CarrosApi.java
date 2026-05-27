package com.example.adaptadores.Clases;

/**
 * Enlaces de imágenes de automóviles (mismo patrón que Rick and Morty API).
 * Estas URLs son el campo "src" / "link" que devuelven APIs de fotos como Pexels.
 * Documentación: https://www.pexels.com/api/documentation/
 */
public class CarrosApi {

    private CarrosApi() {
    }

    // BMW 3 Series — 2 ángulos
    public static String bmwImagen1() {
        return "https://images.pexels.com/photos/116675/pexels-photo-116675.jpeg?auto=compress&cs=tinysrgb&w=600";
    }

    public static String bmwImagen2() {
        return "https://images.pexels.com/photos/2127738/pexels-photo-2127738.jpeg?auto=compress&cs=tinysrgb&w=600";
    }

    // Toyota Corolla — 2 ángulos
    public static String toyotaImagen1() {
        return "https://images.pexels.com/photos/162553/pexels-photo-162553.jpeg?auto=compress&cs=tinysrgb&w=600";
    }

    public static String toyotaImagen2() {
        return "https://images.pexels.com/photos/112460/pexels-photo-112460.jpeg?auto=compress&cs=tinysrgb&w=600";
    }

    // Ford Mustang — 2 ángulos
    public static String fordImagen1() {
        return "https://images.pexels.com/photos/1592384/pexels-photo-1592384.jpeg?auto=compress&cs=tinysrgb&w=600";
    }

    public static String fordImagen2() {
        return "https://images.pexels.com/photos/2445548/pexels-photo-2445548.jpeg?auto=compress&cs=tinysrgb&w=600";
    }
}
