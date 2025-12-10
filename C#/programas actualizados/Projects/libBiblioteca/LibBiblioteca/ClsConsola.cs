using System;

namespace Servicios
{
    public class ClsConsola
    {
        public static string Leer()
        {
            return Console.ReadLine();
         }
        public static Tipo Leer<Tipo>(string prmEtiqueta)
        {
            do
            {
                EscribirSaltarlinea(prmEtiqueta);
                Tipo varResultado = default(Tipo);
                if (ClsConversor.Convertir<string,Tipo>(Leer(), ref varResultado))
                {
                    return varResultado;
                }
                else
                {
                    EscribirSaltarLinea("El dato ingresado no es valido Se esperaa un" + typeof(Tipo).ToString());
                    EsperarTecla();
                    LimpiarPantalla();
                }
            } while (true);
        }
        public static void LimpiarPantalla()
        {
            Console.Clear();
        }
        public static void Escribir(string prmEtiqueta)
        {
            Console.Write(prmEtiqueta);
        }
        public static void EscribirSaltarLinea<Tipo>(Tipo prmTexto)
        {
            Console.Write(prmTexto);
            Console.WriteLine();
        }
        public static void EsperarTecla()
        {
            EscribirSaltarLinea("Presione cualquier tecla para continuar...");
            Console.ReadKey();
        }
        public static void Pausar(string prmMensaje)
        {
            EscribirSaltarlinea(prmMensaje);
            EsperarTecla();
        }
        private static void EscribirSaltarlinea(string prmMensaje)
        {
            Console.WriteLine(prmMensaje);
        }
        public static void Escribir<Tipo>(string prmEtiqueta, Tipo prmValor)
        {
            EscribirSaltarLinea(prmEtiqueta);
            EscribirSaltarLinea(prmValor);
        }
       
    }
}
