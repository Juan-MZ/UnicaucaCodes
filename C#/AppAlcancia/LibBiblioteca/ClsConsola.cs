using System;
using System.Collections.Generic;
    

namespace Servicios
{
    public class ClsConsola
    {
        #region Heramientas basicas 
        public static void InsertarSeparador(string prmCaracter, int prmLongitud)
        {
            for (int varIterador = 0; varIterador < prmLongitud; varIterador++)
            {
                Escribir(prmCaracter);
            }
            EscribirSaltarLinea("");
        }
        public static void SaltarLinea()
        {
            Console.WriteLine();
        }
        public static void LimpiarPantalla()
        {
            Console.Clear();
        }
        public static void Pausar(string prmMensaje)
        {
            EscribirSaltarlinea(prmMensaje);
            EsperarTecla();
        }
        public static void EsperarTecla()
        {
            EscribirSaltarLinea("Presione cualquier tecla para continuar...");
            Console.ReadKey();
        }
        public static void InsertarEncabezado(string prmEncabezado)
        {
            InsertarSeparador("*", 80);
            EscribirSaltarLinea(prmEncabezado);
            InsertarSeparador("*", 80);
        }
        public static void MostrarValor(int prmCantidad,string prmEtiqueta)
        {
            Console.WriteLine("El valor de ",prmEtiqueta," es:",  prmCantidad);
        }
        public static void MostrarValor(float prmCantidad, string prmEtiqueta)
        {
            Console.WriteLine("El valor de ", prmEtiqueta, " es:", prmCantidad);
        }
        public static void MensajeEmergente(string prmTitulo, string prmTexto)//llevar a mensajeia
        {
            InsertarSeparador("*", 100);
            Escribir("[");
            Escribir(prmTitulo);
            Escribir("]: ");
            Escribir(prmTexto);
            EscribirSaltarLinea(".");
            InsertarSeparador("*", 100);
            EsperarTecla();
        }
        public static TipoDestino Conversion<TipoOrigen, TipoDestino>(TipoOrigen prmOrigen, TipoDestino prmDestino)
        {
            return prmDestino = (TipoDestino)Convert.ChangeType(prmOrigen, typeof(TipoDestino));
        }
        #endregion
        #region Leer
        public static string Leer()
        {
            return Console.ReadLine();
        }
        public static Tipo Leer<Tipo>(string prmEtiqueta)
        {
            do
            {
                Escribir(prmEtiqueta);
                Tipo varResultado = default(Tipo);
                if (ClsValidador.Convertir<string,Tipo>(Leer(), ref varResultado))
                {
                    return varResultado;
                }
                else
                {
                    EscribirSaltarLinea("El dato ingresado no es valido Se espera un" + typeof(Tipo).ToString());
                    EsperarTecla();
                    LimpiarPantalla();
                }
            } while (true);
        }
        public  static int LeerConTope(string prmEtiqueta, int prmTopeinferior, int prmTopesuperior)
        {
            int VarDato;
            do
            {
                SaltarLinea();
                VarDato = Leer<int>("Ingrese un valor entre [" + prmTopeinferior + ".." + prmTopesuperior + "] para <" + prmEtiqueta + ">:= ");                
                if (VarDato < prmTopeinferior || VarDato > prmTopesuperior)
                {
                    InsertarSeparador("*", 80);
                    Console.WriteLine("[ERROR]:El dato ingresado no es valido porque esta fuera del rango entre [" + prmTopeinferior + ".." + prmTopesuperior + "]");
                    InsertarSeparador("*", 80);
                    EsperarTecla();
                }
            } while (VarDato < prmTopeinferior || VarDato > prmTopesuperior);
            return VarDato;
        }//hacer de tipo      
        public static float LeerConTope(string prmEtiqueta, float prmTopesuperior, float prmTopeinferior)
        {
            float VarDato;
            do
            {
                SaltarLinea();
                VarDato = Leer<float>("Ingrese un valor entre [" + prmTopeinferior + ".." + prmTopesuperior + "] para <" + prmEtiqueta + ">:= ");               
                if (VarDato < prmTopeinferior || VarDato > prmTopesuperior)
                {
                    InsertarSeparador("*", 80);
                    Console.WriteLine("[ERROR]:El dato ingresado no es valido porque esta fuera del rango entre [" + prmTopeinferior + ".." + prmTopesuperior + "]");
                    InsertarSeparador("*", 80);
                    EsperarTecla();
                }
            } while (VarDato < prmTopeinferior || VarDato > prmTopesuperior);
            return VarDato;
        }       
        public static int LeerRango(string prmEtiqueta, int prmTopeInferior, int prmTopeSuperior)
        {
            int varResultado = 0;
            do
            {
                Escribir("Ingrese un valor entre ", prmTopeInferior);
                Escribir("..", prmTopeSuperior);
                Escribir("para");
                varResultado = Leer<int>(prmEtiqueta);
                if (ClsValidador.EstaNumeroEntre(varResultado, prmTopeInferior, prmTopeSuperior) == false)
                {
                    Console.WriteLine("[ERROR]:El dato ingresado no es valido porque esta fuera del rango entre", +prmTopeInferior, "..", +prmTopeSuperior);
                }
            } while (ClsValidador.EstaNumeroEntre(varResultado, prmTopeInferior, prmTopeSuperior) == false);
            return varResultado;
        }
        #endregion
        #region Leer Arreglos unidimensionales
        public static void LeerVector(int []prmVector,string prmEtiqueta, int prmLongitud)
        {
            InsertarEncabezado("[AVISO: Ingreso de Datos al Vector]");
            SaltarLinea();
            int Valor;
            for (int i = 0; i < prmLongitud; i++)
            {
                Valor = Leer<int>(prmEtiqueta);                
                prmVector[i] = Valor;
            }
            InsertarEncabezado("[CONFIRMACION]: Datos Correctamente ingresados al Vector.");
            EsperarTecla();
            LimpiarPantalla();
        }
        public static int  LeerVector(string prmEtiqueta, int prmLongitud)
        {
            int []varVectorResultado = new int [prmLongitud];
            InsertarEncabezado("AVISO: Ingreso de Datos al Vector");
            for (int varIndice = 0; varIndice < prmLongitud; varIndice++)
            {
               Console.Write("Ingrese un valor para <", prmEtiqueta,"[",varIndice,"]>:= ");                
                varVectorResultado[varIndice] = Convert.ToInt32(Console.ReadLine());
            }
            MensajeEmergente("CONFIRMACION", " Datos Correctamente ingresados al Vector");
            return varVectorResultado[prmLongitud];//duda ¿si va asi?
        }
        public static int[] LeerVectorEnteroCon2Sin(string prmEtiqueta, int prmLongitud, int prmTopeInferior, int prmTopeSuperior)
        {
            int[] varVectorResultado = new int[prmLongitud];            
            for (int varIndice = 0; varIndice < prmLongitud; varIndice++)
            {

                string varEtiqueta=default(string);                              
                varEtiqueta =(prmEtiqueta+"["+varIndice +"]");                                     
                varVectorResultado[varIndice] = LeerConTope(varEtiqueta, prmTopeInferior, prmTopeSuperior);
            }
            return varVectorResultado;
        }
        public static int LeerVectorConTopes(string prmEtiqueta, int prmLongitud, int prmTopinferior, int prmTopsuperior)
        {
            int[] varVector = new int [prmLongitud];
           
            InsertarEncabezado("[AVISO: Ingreso de Datos al Vector]");
            for (int i = 0; i < prmLongitud; i++)
            {
                do
                {
                    varVector[i] = LeerRango(prmEtiqueta, prmTopinferior,prmTopsuperior);                    
                    if (varVector[i] < prmTopinferior || varVector[i] > prmTopsuperior)
                    {
                        Console.WriteLine("[ERROR]:El dato ingresado no es valido porque esta fuera del rango entre [", prmTopinferior,"...",prmTopsuperior,"]" );
                    }
                } while (varVector[i] < prmTopinferior || varVector[i] > prmTopsuperior);
            }
            InsertarEncabezado("[CONFIRMACION]: Datos Correctamente ingresados al Vector.");
            EsperarTecla();
            LimpiarPantalla();
            return varVector[prmLongitud];
        }
        public static void LeerVectorConTopesParaMenu(int[] prmVector, string prmEtiqueta, int prmLongitud, int prmTopinferior, int prmTopsuperior, bool prmSinRepetir)
        {
            for (int VarContador = 0; VarContador < prmLongitud; VarContador++)
            {
                int VarValidacion = 0;
                do
                {

                    Console.WriteLine("Ingrese un valor entre["+ prmTopinferior+"..."+ prmTopsuperior+"] para <"+ prmEtiqueta+" ["+ VarContador+"]>:=");
                    prmVector[VarContador] =VarContador;

                    if (prmVector[VarContador] < prmTopinferior || prmVector[VarContador] > prmTopsuperior)
                    {
                        Console.WriteLine("[ERROR]:El dato ingresado no es valido porque esta fuera del rango entre [", prmTopinferior,"...", prmTopsuperior,"]");
                    }
                    for (int VarRepetir = 0; VarRepetir < VarContador; VarRepetir++)
                    {
                        if (prmVector[VarContador] == prmVector[VarRepetir] && prmSinRepetir == true && VarContador != 0)
                        {
                            EscribirSaltarlinea("[ERROR]:El dato ingresado es igual a uno de los anteriores.");
                            VarContador--;
                            VarValidacion = 1;
                        }
                        else
                        {
                            VarValidacion = 1;
                        }
                        VarValidacion = 0;
                    }
                } while ((prmVector[VarContador] < prmTopinferior || prmVector[VarContador] > prmTopsuperior) && VarValidacion == 0);
            }
        }
        public static int LeerVectorSinRepetir(string prmEtiqueta, int prmLongitud, int prmTopinferior, int prmTopsuperior, bool prmSinRepetir)
        {
            int[] varVector = new int[prmLongitud];
            
            InsertarEncabezado("[AVISO: Ingreso de Datos al Vector]");
            for (int VarContador = 0; VarContador < prmLongitud; VarContador++)
            {
                int VarValidacion = 0;
                do
                {
                    Console.WriteLine("Ingrese un valor entre[", prmTopinferior, "...", prmTopsuperior, "] para <", prmEtiqueta, " [", VarContador, "]>:=");                                                       
                    varVector[VarContador] = VarContador;                    

                    if (varVector[VarContador] < prmTopinferior || varVector[VarContador] > prmTopsuperior)
                    {
                        Console.WriteLine("[ERROR]:El dato ingresado no es valido porque esta fuera del rango entre [", prmTopinferior,"..", prmTopsuperior,"]");
                    }
                    for (int VarRepetir = 0; VarRepetir < VarContador; VarRepetir++)
                    {
                        if (varVector[VarContador] == varVector[VarRepetir] && prmSinRepetir == true && VarContador != 0)
                        {
                            EscribirSaltarlinea("[ERROR]:El dato ingresado es igual a uno de los anteriores.");
                            VarContador--;
                            VarValidacion = 1;
                        }
                        else
                        {
                            VarValidacion = 1;
                        }
                        VarValidacion = 0;
                    }
                } while ((varVector[VarContador] < prmTopinferior || varVector[VarContador] > prmTopsuperior) && VarValidacion == 0);
            }
            InsertarEncabezado("[CONFIRMACION]: Datos Correctamente ingresados al Vector.");
            EsperarTecla();
            LimpiarPantalla();
            return varVector[prmLongitud];
        }
        public static int LeerLongitudVector(int prmTopinferior, int prmTopsuperior)
        {
            int VarLongitud = LeerConTope("Longitud para nuevo vector de enteros", prmTopsuperior,prmTopinferior);
            return VarLongitud;
        }        
        public static int LeerVectorConLongitud(int[] prmVector, int prmLongitud)
        {
            InsertarEncabezado("[EJECUTANDO:Lectura de un vector con longitud <n>]");
            prmLongitud = LeerLongitudVector(1, 10);
            LeerVector(prmVector, "Numeros", prmLongitud);
            return prmLongitud;
        }
        public static int LeerPosiblesValores(string prmEtiqueta, int []prmVectorPosiblesValores, int prmNumeroPosiblesValores)
        {
            int varResultado;
            bool varEsValido;
            do
            {
                varEsValido = true;
                Escribir("Ingrese un valor para "+ prmEtiqueta+" Solo se permiten los siguientes valores ");
                EscribirVectorConPosiblesValores(prmVectorPosiblesValores, prmNumeroPosiblesValores);
                Console.WriteLine(">:=");
                varResultado = Convert.ToInt32(Console.ReadLine());                
                if (ExisteLineaEnVector(varResultado, prmVectorPosiblesValores, prmNumeroPosiblesValores) == false)
                {
                    InsertarSeparador("*", 80);
                    EscribirSaltarLinea("ERROR: El valor ingresado no es valido");
                    Escribir("Solo se permiten los siguientes valores: ");
                    EscribirVectorConPosiblesValores(prmVectorPosiblesValores, prmNumeroPosiblesValores);
                    EscribirSaltarLinea("");
                    InsertarSeparador("*", 80);
                    EsperarTecla();
                    varEsValido = false;
                }
            } while (varEsValido == false);
            return varResultado;
        }

        #endregion
        #region Leer Arreglos bidimensioal
        public static void LeerMatriz(int [,]prmMatriz, int prmFilas, int prmColumnas)
        {
            for (int varfila = 0; varfila < prmFilas; varfila++)
            {
                for (int varcolumna = 0; varcolumna < prmColumnas; varcolumna++)
                {
                    Console.WriteLine("Ingrese el elemento en la posicion [", varfila, varcolumna, "]");
                    prmMatriz[varfila, varcolumna] = Convert.ToInt32(Console.ReadLine());                  
                }
            }
        }
        public static void LeerMatrizConTopes(string prmEtiqueta, int prmFilas, int prmColumnas, int prmTopinferior, int prmTopsuperior)
        {
            int[,] varMatriz = new int[prmFilas,prmColumnas];

            InsertarEncabezado("[AVISO: Ingreso de Datos a la Matriz]");
            SaltarLinea();         
                    
            for (int varfila = 0; varfila < prmFilas; varfila++)
            {
                for (int varcolumna = 0; varcolumna < prmColumnas; varcolumna++)
                {                
                    do
                    {
                        Console.WriteLine("Ingrese un valor entre [", prmTopinferior,"...", prmTopsuperior,"] para <", prmEtiqueta,"[", varfila,"][", varcolumna,"]>:=");
                        varMatriz[varfila, varcolumna] = Convert.ToInt32(Console.ReadLine());

                        if (varMatriz[varfila,varcolumna] < prmTopinferior || varMatriz[varfila, varcolumna] > prmTopsuperior)
                        {
                            Console.WriteLine("[ERROR]:El dato ingresado no es valido porque esta fuera del rango entre [", prmTopinferior, "...", prmTopsuperior, "]");                           
                        }
                    } while (varMatriz[varfila, varcolumna] < prmTopinferior || varMatriz[varfila, varcolumna] > prmTopsuperior);
                }
            }
            InsertarEncabezado("[CONFIRMACION]: Datos Correctamente ingresados a la Matriz.");
            EsperarTecla();
            LimpiarPantalla();
        }
        public static void LeerMatrizSinRepetir(string prmEtiqueta, int prmFilas, int prmColumnas, int prmTopinferior, int prmTopsuperior, bool prmSinRepetir)
        {
            int[,] varMatriz = new int[prmFilas, prmColumnas];
            InsertarEncabezado("[AVISO: Ingreso de Datos a la Matriz]");
            SaltarLinea();
            for (int VarContador1 = 0; VarContador1 < prmFilas; VarContador1++)
            {
                for (int VarContador2 = 0; VarContador2 < prmColumnas; VarContador2++)
                {
                    int VarValidacion = 0;
                    do
                    {
                        Console.WriteLine("Ingrese un valor entre [", prmTopinferior,"...", prmTopsuperior,"] para <",prmEtiqueta,"[", VarContador1,"][", VarContador2,"]>:=");
                        varMatriz[VarContador1, VarContador2] = Convert.ToInt32(Console.ReadLine());// como mejorar para que no sea un short
                        
                        if (varMatriz[VarContador1,VarContador2] < prmTopinferior || varMatriz[VarContador1,VarContador2] > prmTopsuperior)
                        {
                            Console.WriteLine("[ERROR]:El dato ingresado no es valido porque esta fuera del rango entre [", prmTopinferior, "...", prmTopsuperior, "]");                            
                        }
                        for (int VarRepetir1 = 0; VarRepetir1 < VarContador1; VarRepetir1++)
                        {
                            for (int VarRepetir2 = 0; VarRepetir2 < VarContador2; VarRepetir2++)
                            {
                                if (varMatriz[VarContador1,VarContador2] == varMatriz[VarRepetir1,VarRepetir2] && prmSinRepetir == true && (VarContador1 != 0 && VarContador2 != 0))
                                {
                                    EscribirSaltarLinea("[ERROR]:El dato ingresado es igual a uno de los anteriores.");
                                    VarContador1--;
                                    VarContador2--;
                                    VarValidacion = 1;
                                }
                                else
                                {
                                    VarValidacion = 1;
                                }
                                VarValidacion = 0;
                            }
                        }
                    } while ((varMatriz[VarContador1,VarContador2] < prmTopinferior || varMatriz[VarContador1,VarContador2] > prmTopsuperior) && VarValidacion == 0);
                }
            }
            InsertarEncabezado("[CONFIRMACION]: Datos Correctamente ingresados a la Matriz.");
            EsperarTecla();
            LimpiarPantalla();
        }
        #endregion
        #region llenadoautomatico
        public static void LlenarVectorAutomatico(int[] prmVector, int prmLongitud, int prmValor) 
        {
            for (int i=0;i < prmLongitud; i++) {
                prmVector[i] = prmValor;
            }
        }
        #endregion
        #region Escribir
        public static void Escribir(string prmEtiqueta)
        {
            Console.Write(prmEtiqueta);
        }
        public static void EscribirSaltarLinea<Tipo>(Tipo prmTexto)
        {
            Console.Write(prmTexto);
            Console.WriteLine();
        }
        public static void EscribirSinSaltarLinea<Tipo>(Tipo prmTexto)
        {
            Console.Write(prmTexto);
            Console.WriteLine();
        }
        private static void EscribirSaltarlinea(string prmMensaje)
        {
            Console.WriteLine(prmMensaje);
        }
        public static void EscribirSinSaltarLinea<Tipo>(string prmEtiqueta, Tipo prmValor)
        {
            Escribir(prmEtiqueta);
            EscribirSinSaltarLinea(prmValor);
        }
        public static void Escribir<Tipo>(string prmEtiqueta, Tipo prmValor)
        {
            EscribirSaltarLinea(prmEtiqueta);
            EscribirSaltarLinea(prmValor);
        }
        public static void EscribirValorDeEntero(string prmEtiqueta, int prmValor)
        {
            Escribir("El valor de <" + prmEtiqueta + "> es: " + prmValor);
            ClsConsola.SaltarLinea();
        }
        public static void EscribirValorDeFloat(string prmEtiqueta, float prmValor)
        {
            Escribir("El valor de <" + prmEtiqueta + "> es: " + prmValor);
        }
        #endregion
        #region Escribir Arreglo unidimensionales
        public static void EscribirVector(int []prmVector,string prmEtiqueta, int prmLongitud)
        {
            InsertarEncabezado("[AVISO: Impresion de Datos provenientes del vector<"+prmEtiqueta+">]");
            SaltarLinea();
            for (int i = 0; i <= (prmLongitud - 1); i++)
            {
               Console.WriteLine("<"+ prmEtiqueta+"["+ i+"]:="+ prmVector[i]+">" );
            }
            InsertarEncabezado("[AVISO]: Final de datos del vector");
            EsperarTecla();
            LimpiarPantalla();
        }
        public static void EscribirVector(string prmEtiqueta,int[] prmVector , int prmLongitud)
        {
            for (int varIndice = 0; varIndice < prmLongitud; varIndice++)
            {
                Console.WriteLine("<", prmEtiqueta,"[", varIndice,"]:=", prmVector[varIndice],">");
            }
            SaltarLinea();
        }
        public static void EscribirVectorEnunciado(string prmEtiqueta, int[] prmVector, int prmLongitud)
        {
            ClsConsola.Escribir(prmEtiqueta + "[");
            for (int i = 0; i < prmLongitud; i++)
            {
                Console.Write(prmVector[i]);
                if (i < prmLongitud-1)
                    ClsConsola.Escribir(",");
            }
            Escribir("]");
        }
        public static void EscribirVectorConEtiqueta(int []prmVector,string prmEtiqueta, int prmLongitud)
        {
            InsertarSeparador("*", 80);
            SaltarLinea();
            Console.WriteLine("[AVISO: Impresion de Datos provenientes del vector <", prmEtiqueta,">]");
            SaltarLinea();
            InsertarSeparador("*", 80);
            SaltarLinea();
            for (int i = 0; i < (prmLongitud); i++)
            {
                Console.WriteLine("<",prmEtiqueta,"[",i,"]:=", prmVector[i],">");
            }
            SaltarLinea();
            InsertarEncabezado("[AVISO]: Final de datos del vector");
        }
        public static void EscribirVectorConEtiqueta1(int []prmVector, string prmEtiqueta, int prmLongitud)
        {
            InsertarSeparador("*", 80);
            SaltarLinea();
            Console.WriteLine("[AVISO: Impresion de Datos provenientes del vector <",prmEtiqueta, ">]");
            SaltarLinea();
            InsertarSeparador("*", 80);
            SaltarLinea();
            for (int i = 1; i < (prmLongitud); i++)
            {
                Console.WriteLine("<", prmEtiqueta,"[", i,"]:=", prmVector[i],">");
            }
            SaltarLinea();
            InsertarEncabezado("[AVISO]: Final de datos del vector");
        }
        public static void EscribirVectorConLongitudVector(int []prmVector, int []prmVector2,string prmEtiqueta, int prmLongitud)
        {
            InsertarSeparador("*", 100);
            SaltarLinea();
            Console.WriteLine("[AVISO: Impresion de Datos provenientes del vector <%s>]", prmEtiqueta);
            SaltarLinea();
            InsertarSeparador("*", 100);
            SaltarLinea();
            for (int i = 0; i < prmLongitud; i++)
            {
                Console.WriteLine("<%s[%i]:=%i>\n", prmEtiqueta, prmVector2[i], prmVector[prmVector2[i]]);
            }
            InsertarSeparador("-", 40);
        }
        public static void EscribirVectorConPosiblesValores(int []prmVector, int prmLongitud)
        {
            Escribir("[");
            for (int varIndice = 0; varIndice < prmLongitud; varIndice++)
            {
                Console.WriteLine(prmVector[varIndice]);
                 
                if (varIndice < prmLongitud - 1)
                {
                    Escribir(",");
                }
            }
            Escribir("]");
        }
        public static void EscribirVectorConIndiceVector(string prmEtiqueta, int[] vectorCMxD, int[] vectorDenominaciones, int Denominaciones)
        {
            for (int varIndice = 0; varIndice < Denominaciones; varIndice++)
            {
                ClsConsola.EscribirSaltarlinea("<"  +prmEtiqueta + "[" + vectorDenominaciones[varIndice] + "]>: " + vectorCMxD[varIndice]);
                ClsConsola.SaltarLinea();
            }
        }
        #endregion
        #region Escribir arreglo bidimensional
        public static void MostrarMatriz(int [,]prmMatriz, int prmFilas, int prmColumnas)
        {
            EscribirSaltarlinea("Matriz:");
            for (int varfila = 0; varfila < 3; varfila++)
            {
                for (int varcolumna = 0; varcolumna < 3; varcolumna++)
                {
                    Console.Write(" " + prmMatriz[varfila, varcolumna]);
                }
                Console.WriteLine();

            }
        }
        #endregion
        #region Consultas
        public static bool ExisteLineaEnVector(int prmDato, int []prmVector, int prmLongitud)
        {
            int contador = 0;
            for (int varIndice = 0; varIndice < prmLongitud; varIndice++)
            {
                if (prmVector[varIndice] == prmDato)
                {
                    contador++;
                }
            }
            if (contador > 0)
            {
                //("Si existe");
                return true;
            }
            else
            {
                //("No existe");
                return false;
            }
        }
        public static void Vaciar(int []prmVector, int prmLongitud)
        {
            for (int i = 0; i < prmLongitud; i++)
            {
                prmVector[i] = 0;
            }
        }

        #endregion
        #region Ordenamiento
        public static void OrdenarVectorAsc(int[] prmVector, int prmLongitud)
        {
            int VarAuxiliar;
            for (int i = 0; i < prmLongitud; i++)
            {
                for (int j = i+1; j < prmLongitud; j++)
                {
                    if (prmVector[i] > prmVector[j])
                    {
                        VarAuxiliar = prmVector[i];
                        prmVector[i] = prmVector[j];
                        prmVector[j] = VarAuxiliar;
                    }
                }
            }
        }
        public static void OrdenarVectorDesc(int[] prmVector, int prmLongitud)
        {
            int VarAuxiliar;
            for (int i = 0; i < prmLongitud; i++)
            {
                for (int j = i + 1; j < prmLongitud; j++)
                {
                    if (prmVector[i] < prmVector[j])
                    {
                        VarAuxiliar = prmVector[i];
                        prmVector[i] = prmVector[j];
                        prmVector[j] = VarAuxiliar;
                    }
                }
            }
        }
        public static void Ordenar(int []prmVector, int prmLongitud, bool prmPorAscendente)
        {
            if (prmPorAscendente == true)
            {
                for (int varIterador = 0; varIterador < prmLongitud; varIterador++)
                {
                    for (int varIndice = 0; varIndice < prmLongitud; varIndice++)
                    {
                        if (prmVector[varIndice] > prmVector[varIndice +1])// aqui lio
                        {
                            int auxAscendente = prmVector[varIndice + 1];
                            prmVector[varIndice + 1] = prmVector[varIndice];
                            prmVector[varIndice] = auxAscendente;
                        }
                    }
                }
            }
            else
            {
                for (int varIterador = 0; varIterador < prmLongitud; varIterador++)
                {
                    for (int varIndice = 0; varIndice < prmLongitud - 1; varIndice++)
                    {
                        if (prmVector[varIndice] < prmVector[varIndice + 1])
                        {
                            int auxAscendente = prmVector[varIndice];
                            prmVector[varIndice] = prmVector[varIndice + 1];
                            prmVector[varIndice + 1] = auxAscendente;
                        }
                    }
                }
            }
        }
        #endregion
        #region saldo
        public static void MultSaldo(string prmEtiqueta, int []vectorCMxD, int []vectorDenominaciones, int Denominaciones)
        {
            int mult;

            for (int varIndice = 0; varIndice < Denominaciones; varIndice++)
            {
                Console.Write("<"+prmEtiqueta+"[",vectorDenominaciones[varIndice]+"]>: ");
                mult = vectorCMxD[varIndice] * vectorDenominaciones[varIndice];
                Console.Write(mult);
                ClsConsola.SaltarLinea();
            }
        }
        #endregion

    }
}
