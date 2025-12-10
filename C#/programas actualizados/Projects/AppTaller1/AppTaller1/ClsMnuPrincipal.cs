using System;
using System.Collections.Generic;
using System.Linq;
using System.Text;
using System.Threading.Tasks;
using Servicios;


namespace appConsCalculadora 
{
    class ClsMnuPrincipal:ClsMenu
    {
        #region metodos
        public static void evDividir()
        {
            int varResultado = default(int);
            ClsConsola.EscribirSaltarLinea("Operacion Dividir\n");
            if (ClsAritmetica.Dividir(ClsConsola.Leer<int>("Ingrese un valor numerico para operando-1"), ClsConsola.Leer<int>("Ingrese un valor numerico para el operando-2"), ref varResultado) == true)
            {
                ClsConsola.Escribir("El resultado de la división es", varResultado);
                ClsConsola.EsperarTecla();
            }
        }
        public static void evMultiplicar()
        {
            int varResultado = default(int);
            ClsConsola.EscribirSaltarLinea("Operacion Multiplicar\n");
            if (ClsAritmetica.Multiplicar(ClsConsola.Leer<int>("Ingrese un valor numerico para operando-1"), ClsConsola.Leer<int>("Ingrese un valor numerico para el operando-2"), ref varResultado) == true)
            {
                ClsConsola.Escribir("El resultado de la multiplicación es", varResultado);
                ClsConsola.EsperarTecla();
            }
        }
        public static void evSumar()
        {
            int varResultado = default(int);
            ClsConsola.Escribir("Operación suma\n");
            if (ClsAritmetica.Sumar(ClsConsola.Leer<int>("Ingrese un valor numerico para operando-1"), ClsConsola.Leer<int>("Ingrese un valor numerico para operando-2"), ref varResultado) == true)
            {
                ClsConsola.Escribir("El resultado de la suma es", varResultado);
                ClsConsola.EsperarTecla();
            }
            else
            {
                ClsConsola.EscribirSaltarLinea(darAsunto());
                ClsConsola.EscribirSaltarLinea(darMensaje());
                ClsConsola.EsperarTecla();
            }

        }
        public static void evRestar()
        {
            int varResultado = default(int);
            ClsConsola.EscribirSaltarLinea("Operacion Resta\n");
            if (ClsAritmetica.Restar(ClsConsola.Leer<int>("Ingrese un valor numerico para operando-1"), ClsConsola.Leer<int>("Ingrese un valor numerico para operando-2"), ref varResultado) == true)
            {
                ClsConsola.Escribir("El resultado de la resta es", varResultado);
                ClsConsola.EsperarTecla();
            }
        }

        #endregion
        protected override void Configurar()
        {
            atrNumeroItems = 6;
            atrVectorItems = new string[atrNumeroItems];
            atrVectorItems[0] = "App Calculadora - MENÚ PRINCIPAL";
            atrVectorItems[1] = "Suma.";
            atrVectorItems[2] = "Resta.";
            atrVectorItems[3] = "Multiplicar.";
            atrVectorItems[4] = "Dividir.";
            atrVectorItems[5] = "Salir.";
        }
        protected override void procesar()
        {
            ClsConsola.LimpiarPantalla();
            switch (atrOpcionElegida)
            {
                case 1:
                    evSumar();
                    break;
                case 2:
                    evRestar();
                    break;
                case 3:
                    evMultiplicar();
                    break;
                case 4:
                    evDividir();
                    break;
                case 5: ClsConsola.Pausar("Ha salido del menú..."); break;
                case 6: ClsConsola.Pausar("La opción ingresada no existe en este menú..."); break;
            }
        }
    }
}
