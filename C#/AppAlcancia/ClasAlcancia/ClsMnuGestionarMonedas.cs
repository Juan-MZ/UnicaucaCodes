using System;
using Servicios;
using System.Collections.Generic;
using System.Threading.Tasks;
using appAlcancia.CapaDominio;

namespace appAlcancia.Presentacion.Consola
{
    public class ClsMnuGestionarMonedas:ClsMenu
    {
		#region atributos
		private static int atrIngreso;
		private static int atrComprobador;
		private static int atrExtraer;
		#endregion
		#region IngresarMonedas
		public static void evInsertarMoneda()
		{
			char VarComprobador = 'S';
			do
			{
				ClsConsola.LimpiarPantalla();
				ClsConsola.InsertarEncabezado("[Ejecutando: INSERTAR MONEDA EN ALCANCIA]");
				LeerDenominaciones();
				if (ClsAlcancia.darCantidadMonedas() <= ClsAlcancia.darCapacidad())
				{
					ClsConsola.InsertarEncabezado("[CONFIRMACION]: La Moneda ha sido ingresada exitosamente.");
					ClsConsola.EsperarTecla();
					ClsAlcancia.MostrarCantidadporDenominacionEx();
					ClsAlcancia.MostrarSaldoCantidadeIndice();
					ClsConsola.SaltarLinea();
					ClsConsola.InsertarSeparador("*", 100);
					ClsConsola.SaltarLinea();
				}
				else
				{
					ClsConsola.Escribir("ERROR: La Moneda no se pudo ingresar debido a:");
					ClsConsola.EscribirSaltarLinea("No hay espacio disponible en la Alcancia.\n");
					ClsAlcancia.ponerCantidadMonedas(ClsAlcancia.darCantidadMonedas() - 1);
					ClsAlcancia.darCantidadMonedasDenominacion()[atrIngreso]--;
					ClsAlcancia.ponerCantidadMonedasDenominacion(ClsAlcancia.darCantidadMonedasDenominacion());
					ClsAlcancia.ponerSaldoTotal(ClsAlcancia.darSaldoTotal() + atrIngreso);
					ClsAlcancia.ponerPorcentajeLlenadoAlcancia((100 / ClsAlcancia.darCapacidad()) * ClsAlcancia.darCantidadMonedas());
				}
				ClsConsola.InsertarSeparador("-", 100);
				VarComprobador = ClsConsola.Leer<char>("Desea repetir la Operacion? [Pulse 'S' o 's' para repetir. Cualquier otra Tecla para Salir]:=");
			} while (VarComprobador == 'S' || VarComprobador == 's');
		}
		private static void LeerDenominaciones()
		{
			atrIngreso = -1;
			int VarValidacion = 0;
			ClsConsola.SaltarLinea();
			do
			{
				ClsConsola.EscribirVectorEnunciado("Ingrese un valor para Denominacion contemplado entre ", ClsAlcancia.darDenominacionesPermitidas(), ClsAlcancia.darNumeroDenominacionesPermitidas());
				atrIngreso = ClsConsola.Leer<int>(">:=");
				ClsConsola.SaltarLinea();
				if (ClsAlcancia.darCantidadMonedas() <= ClsAlcancia.darCapacidad())
				{
					for (int j = 0; j < ClsAlcancia.darNumeroDenominacionesPermitidas(); j++)
					{
						if (atrIngreso == ClsAlcancia.darDenominacionesPermitidas()[j])
						{
							atrComprobador = j;
							VarValidacion = 1;
						}
					}
					if (VarValidacion == 0)
					{
						ClsConsola.InsertarEncabezado("[ERROR: El valor ingresado no es Valido.]");
						ClsConsola.SaltarLinea();
						ClsConsola.EscribirVectorEnunciado("Solo se permiten los siguientes valores: ", ClsAlcancia.darDenominacionesPermitidas(), ClsAlcancia.darNumeroDenominacionesPermitidas());
						ClsConsola.SaltarLinea();
						ClsConsola.InsertarSeparador("-", 40);
						ClsConsola.EsperarTecla();
						ClsConsola.SaltarLinea();
					}
					else
					{
						ClsConsola.SaltarLinea();
						ClsAlcancia.ponerCantidadMonedas(ClsAlcancia.darCantidadMonedas() + 1);
						ClsAlcancia.darCantidadMonedasDenominacion()[atrComprobador]++;
						ClsAlcancia.ponerCantidadMonedasDenominacion(ClsAlcancia.darCantidadMonedasDenominacion());
                        ClsAlcancia.ponerSaldoTotal(ClsAlcancia.darSaldoTotal() + atrIngreso);
						ClsAlcancia.ponerPorcentajeLlenadoAlcancia((100 / ClsAlcancia.darCapacidad()) * ClsAlcancia.darCantidadMonedas());
						ClsAlcancia.darAtrMonedas()[ClsAlcancia.darCantidadMonedas()-1] = atrIngreso;
						ClsAlcancia.ponerAtrMonedas(ClsAlcancia.darAtrMonedas());
					}
				}
			} while (VarValidacion == 0);
		}
		#endregion
		#region ExtaerMoneda
		public static void evExtrarMoneda()
		{
			char VarComprobador = 'S';
			do
			{
				ClsConsola.LimpiarPantalla();
				ClsAlcancia.MostrarSaldoporCantidadDenominacion();
				ClsConsola.InsertarEncabezado("[Ejecutando: EXTRAER MONEDA EN ALCANCIA]");
				LeerDenominacionesExtraccion();
				if (ClsAlcancia.darCantidadMonedas() <= ClsAlcancia.darCapacidad())
				{
					ClsConsola.InsertarEncabezado("[CONFIRMACION]: La Moneda ha sido extraida exitosamente.");
					ClsConsola.EsperarTecla();
					ClsConsola.SaltarLinea();
					ClsConsola.InsertarSeparador("-", 100);
					ClsConsola.SaltarLinea();
					ClsMnuConsultas.evMostrarSaldoCantidadeIndice();
					ClsConsola.SaltarLinea();
					ClsConsola.InsertarSeparador("-", 100);
					ClsConsola.SaltarLinea();
				}
				ClsConsola.InsertarSeparador("-", 100);
				VarComprobador = ClsConsola.Leer<char>("Desea repetir la Operacion? [Pulse 'S' o 's' para repetir. Cualquier otra Tecla para Salir]:=");
			} while (VarComprobador == 'S' || VarComprobador == 's');
		}
		private static void LeerDenominacionesExtraccion()
		{
			atrExtraer = -1;
			int VarValidacion = 0;
			ClsConsola.SaltarLinea();
			ClsConsola.SaltarLinea();
			do
			{
				ClsConsola.EscribirVectorEnunciado("Ingrese un valor para Denominacion contemplado entre ", ClsAlcancia.darDenominacionesPermitidas(), ClsAlcancia.darNumeroDenominacionesPermitidas());
				atrExtraer = ClsConsola.Leer<int>("]>:=");
				if (ClsAlcancia.darCantidadMonedas() <= ClsAlcancia.darCapacidad())
				{
					for (int j = 0; j < ClsAlcancia.darNumeroDenominacionesPermitidas(); j++)
					{
						if (atrExtraer == ClsAlcancia.darDenominacionesPermitidas()[j])
						{
							VarValidacion = 1;
						}
					}
					if (VarValidacion == 0)
					{
						ClsConsola.InsertarEncabezado("[ERROR: El valor ingresado no es Valido.]");
						ClsConsola.SaltarLinea();
						ClsConsola.EscribirVectorEnunciado("Solo se permiten los siguientes valores: ", ClsAlcancia.darDenominacionesPermitidas(), ClsAlcancia.darNumeroDenominacionesPermitidas());
						ClsConsola.SaltarLinea();
						ClsConsola.InsertarSeparador("-", 40);
						ClsConsola.EsperarTecla();
						ClsConsola.SaltarLinea();
					}
					else
					{
						ClsConsola.SaltarLinea();
						ClsAlcancia.ponerCantidadMonedas(ClsAlcancia.darCantidadMonedas() - 1);
						ClsAlcancia.darCantidadMonedasDenominacion()[atrComprobador]--;
						ClsAlcancia.ponerCantidadMonedasDenominacion(ClsAlcancia.darCantidadMonedasDenominacion());
						ClsAlcancia.ponerSaldoTotal(ClsAlcancia.darSaldoTotal() - atrExtraer);
						ClsAlcancia.ponerPorcentajeLlenadoAlcancia((100 / ClsAlcancia.darCapacidad()) * ClsAlcancia.darCantidadMonedas());
						ClsAlcancia.darAtrMonedas()[ClsAlcancia.darCantidadMonedas()] = atrIngreso;
						ClsAlcancia.ponerAtrMonedas(ClsAlcancia.darAtrMonedas());
					}
				}
			} while (VarValidacion == 0);
		}
		#endregion
    }
}
