using Servicios;
using System;
using Servicios.Mensajeria;
namespace appAlcancia.CapaDominio
{
     public class ClsAlcancia :ClsMensajero
    {
        #region Atributos           
        private static int atrCapacidad;
        private static int[] DenominacionesPermitidas = new int[NumeroDenominacionesPermitidas + 5];
        private static int NumeroDenominacionesPermitidas;
        private static int SaldoTotal;
        private static int CantidadMonedas;
        private static int[] SaldoMonedasDenominacion = new int[1000];
        private static int[] CantidadMonedasDenominacion = new int[NumeroDenominacionesPermitidas + 5];   
        private static int[] atrMonedas = new int[1000];
        private static float atrPorcentajeLlenadoAlcancia;
        #region TrabajarArreglosUnidimensionales
        public static void OrdenarVectorDenominaciones()
        {
            int VarAuxiliar;
            for (int i = 0; i < NumeroDenominacionesPermitidas; i++)
            {
                for (int j = i + 1; j < NumeroDenominacionesPermitidas; j++)
                {
                    if (DenominacionesPermitidas[i] > DenominacionesPermitidas[j])
                    {
                        VarAuxiliar = DenominacionesPermitidas[i];
                        DenominacionesPermitidas[i] = DenominacionesPermitidas[j];
                        DenominacionesPermitidas[j] = VarAuxiliar;
                    }
                }
            }
        }
        #endregion
        #endregion
        #region mutadores
        #region metodos  dar
        public static int darCapacidad()
        {
            return atrCapacidad;
        }
        public static int[] darDenominacionesPermitidas()
        {
            return DenominacionesPermitidas;
        }
        public static int darNumeroDenominacionesPermitidas()
        {
            return NumeroDenominacionesPermitidas;
        }
        public static int darSaldoTotal()
        {
            return SaldoTotal;
        }
        public static int darCantidadMonedas()
        {
            return CantidadMonedas;
        }
        public static int[] darSaldoMonedasDenominacion()
        {
            return SaldoMonedasDenominacion;
        }
        public static int[] darCantidadMonedasDenominacion()
        {
            return CantidadMonedasDenominacion;
        }
        public static int[] darAtrMonedas()
        {
            return atrMonedas;
        }
        public static float darPorcentajeLlenadoAlcancia()
        {
            return atrPorcentajeLlenadoAlcancia;
        }
        #endregion
        #region poner
        public static void ponerAtrMonedas(int[] prmValor)
        {
            atrMonedas = prmValor;
        }
        public static void ponerCapacidad(int prmValor)
        {
            atrCapacidad = prmValor;
        }
        public static void ponerDenominacionesPermitidas(int prmValor, int prmLongitud)
        {
            DenominacionesPermitidas[prmLongitud] = prmValor;
        }
        public static void ponerNumeroDenominacionesPermitidas(int prmValor)
        {
            NumeroDenominacionesPermitidas = prmValor;
        }
        public static void ponerSaldoTotal(int prmValor)
        {
            SaldoTotal = prmValor;
        }
        public static void ponerCantidadMonedas(int prmValor)
        {
            CantidadMonedas = prmValor;
        }
        public static void ponerSaldoMonedasDenominacion(int[] prmValor)
        {
            SaldoMonedasDenominacion = prmValor;
        }
        public static void ponerCantidadMonedasDenominacion(int[] prmValor)
        {
            CantidadMonedasDenominacion = prmValor;
        }
        public static void ponerPorcentajeLlenadoAlcancia(float prmValor)
        {
            atrPorcentajeLlenadoAlcancia= prmValor;
        }
        #endregion
        #endregion
        #region Metodos Alcancia
        #region Preferencias
        public void ConfigurarCapacidadDeMonedas()
        {
            ClsConsola.LimpiarPantalla();
            ClsConsola.SaltarLinea();
            ClsConsola.InsertarEncabezado("[Ejecutando: CONFIGURAR LA CAPACIDAD DE MONEDAS PARA LA ALCANCIA]");
            atrCapacidad = ClsConsola.LeerConTope("Capacidad Monedas", 1, 1000);
            ClsConsola.SaltarLinea();
            ClsConsola.MensajeEmergente("CONFIRMACION"," La Capacidad de la Alcancia se establecio con Exito.");
        }
        public  void ConfigurarDenominacionesAceptadas()
        {
            ClsConsola.LimpiarPantalla();
            ClsConsola.SaltarLinea();
            ClsConsola.InsertarEncabezado("[Ejecutando: CONFIGURAR LAS DENOMINACIONES ACEPTADAS]");
            ponerNumeroDenominacionesPermitidas(NumeroDenominacionesPermitidas = ClsConsola.LeerConTope("Cantidad de Denominaciones Aceptadas", 1, 6));
            ClsConsola.SaltarLinea();
            ClsConsola.MensajeEmergente("CONFIRMACION"," La Capacidad de Denomincaciones Aceptadas por la Alcancia se establecio con Exito.");            
            ClsConsola.LimpiarPantalla();
            ClsConsola.InsertarEncabezado("[Ejecutando: INSERTAR DENOMINACIONES ACEPTADAS POR LA ALCANCIA]");            
            DenominacionesPermitidas=(ClsConsola.LeerVectorEnteroCon2Sin("Denominacion", NumeroDenominacionesPermitidas, 1, 1000));
            OrdenarVectorDenominaciones();            
            ClsConsola.SaltarLinea();
            ClsConsola.MensajeEmergente("CONFIRMACION"," Datos correctamente ingresados al Vector");
            
        }
        public void EstadoAlcancia()
        {
            ClsConsola.LimpiarPantalla();
            ClsConsola.SaltarLinea();
            ClsConsola.InsertarEncabezado("[Ejecutando: VER PREFERENCIAS Y ESTADO DE LA ALCANCIA]");
            ClsConsola.EscribirSinSaltarLinea<int>("El valor de <Capacidad de Mondeda> es:=", atrCapacidad);
            ClsConsola.EscribirSinSaltarLinea<int>("El valor de <Numero Total de Monedas> es:=", CantidadMonedas);
            ClsConsola.EscribirSinSaltarLinea<int>("El valor de <Saldo Total de Monedas> es:= ", SaldoTotal);
            ClsConsola.EscribirSinSaltarLinea("El valor de <Indice (%) de Llenado de Alcancia> es:= "+atrPorcentajeLlenadoAlcancia+"%");          
            ClsConsola.EscribirSinSaltarLinea("El valor de <Denominaciones Aceptadas> es:= ",NumeroDenominacionesPermitidas);
            ClsConsola.SaltarLinea();            
            ClsConsola.EscribirVector( DenominacionesPermitidas,"Denominacion", NumeroDenominacionesPermitidas);
            ClsConsola.SaltarLinea();
            ClsConsola.MensajeEmergente("AVISO", "Final de Datos del Vector");
        }
        #endregion
        #region Metodos Consultas
        public static void MostrarSaldoCantidadeIndice()
        {
            ClsConsola.InsertarEncabezado("[Ejecutando: EXTRACTO DE SALDO Y CANTIDAD TOTAL DE MONEDAS]");
            ClsConsola.SaltarLinea();
            ClsConsola.EscribirValorDeEntero("Número total de monedas", darCantidadMonedas());
            ClsConsola.EscribirValorDeEntero("Saldo total de monedas", darSaldoTotal());
            ClsConsola.EscribirValorDeFloat("Indice (%) de llenado de Alcancía ", darPorcentajeLlenadoAlcancia()); ClsConsola.Escribir("%");
            ClsConsola.SaltarLinea();
            ClsConsola.InsertarSeparador("-", 42);
        }
        public static void MostrarCantidadporDenominacionEx()
        {
            ClsConsola.SaltarLinea();
            ClsConsola.InsertarEncabezado("[AVISO: Impresion de Datos Provenientes del Vector <Cantidad Monedas x Denominacion de>]");
            ClsConsola.EscribirVectorConIndiceVector("Cantidad Monedas x denomicacion de", CantidadMonedasDenominacion, DenominacionesPermitidas, NumeroDenominacionesPermitidas);
            ClsConsola.InsertarSeparador("-", 42);
            ClsConsola.EsperarTecla();
        }
        public static void MostrarSaldoporCantidadDenominacion()
        {
            ClsConsola.InsertarEncabezado("[Ejecutando: EXTRACTO DE SALDO Y CANTIDAD TOTAL DE MONEDAS POR DENOMINACION]");
            ClsConsola.InsertarEncabezado("[AVISO: Impresion de Datos provenientes del Vector <Saldo Monedas x Denominacion de>]");
            ClsConsola.MultSaldo("Saldo Monedas x denomicacion de", darCantidadMonedasDenominacion(), darDenominacionesPermitidas(), darNumeroDenominacionesPermitidas());
            ClsConsola.InsertarSeparador("-", 42);
        }
        public static void MostrarDetalleMonedasAlmacenadas()
        {
            ClsConsola.InsertarEncabezado("[Ejecutando: DETALLE DE MONEDAS ALMACENADAS]");
            ClsConsola.SaltarLinea();
            ClsConsola.EscribirVectorConEtiqueta(darAtrMonedas(), "Moneda", ClsAlcancia.darCantidadMonedas());
            ClsConsola.InsertarSeparador("-", 42);
        }
        public static void MostrarInformeCompleto()
        {
            ClsConsola.InsertarEncabezado("[Ejecutando: INFORME COMPLETO DE EXTRACTO]");
            ClsConsola.SaltarLinea();
            MostrarSaldoCantidadeIndice();
            MostrarCantidadporDenominacionEx();
            MostrarDetalleMonedasAlmacenadas();
            ClsConsola.InsertarSeparador("-", 42);
        }
        #endregion
        #endregion
    }
}
