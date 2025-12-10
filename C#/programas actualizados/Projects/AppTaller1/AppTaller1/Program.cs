using Servicios;
using System.IO;
using System.Collections.Generic;

namespace appConsCalculadora.Presentacion.consola
{
    class Program
    {
        static void Main(string[] args)
        {
            //ClsMnuPrincipal varMnuPrincipal = new ClsMnuPrincipal();           
            //ClsConsola.EsperarTecla();

            #region Crear y Cerrar un Archivo de Texto Plano
            FileStream varArchivo = File.Create("MiArchivo.txt");
            varArchivo.Close();
            #endregion
            #region Abrir, Escribir y Cerrar un Archivo de Texto Plano
            StreamWriter varEscritor = new StreamWriter("MiArchivo.txt");
            varEscritor.WriteLine("Linea 1: Lo que sea");
            varEscritor.Write(ClsConsola.Leer<string>("ingrese un texto cualquiera:"));
            varEscritor.Close();
            #endregion
            #region Abrir, Leer, Imprimir en consola y cerrar un archivo de texto plano
            StreamReader varLector = new StreamReader("MiArchivo.txt");
            while (varLector.EndOfStream == false)
            {
                ClsConsola.EscribirSaltarLinea(varLector.ReadLine());
            }
            ClsConsola.EsperarTecla();
            varEscritor.Close();
            varLector.Close();
            #endregion
            #region Abrir y Cargar los Datos de Archivo en un Arreglo de Cadenas
            varLector = new StreamReader("MiArchivo.txt");
            string[] varVectorDatos = new string[2];
            int varLinea = 0;
            while (varLector.EndOfStream == false)
            {
                varVectorDatos[varLinea] = varLector.ReadLine();
                varLinea++;
            }
            varLector.Close();
            #endregion
            #region Abrir y Cargar los Datos de Archivo en una Lista Genérica Dinámica
            varLector = new StreamReader("MiArchivo.txt");
            List<string> varListaDatos = new List<string>();
            while (varLector.EndOfStream == false)
            {
                varListaDatos.Add(varLector.ReadLine());
            }
            varLector.Close();
            #endregion
            #region Descargar los Datos de una lista de cadenas en un Archivo de Texto Plano
            varListaDatos.Add("Fin de Archivo...");
            varEscritor = new StreamWriter("MiArchivo.txt");
            for (int VarIndice = 0; VarIndice < varListaDatos.Count; VarIndice++)
                varEscritor.WriteLine(varListaDatos[VarIndice]);
            varEscritor.Close();
            #endregion
            #region Abrir un Archivo en Modo Append
            varEscritor = new StreamWriter("MiArchivo.txt", true);
            varEscritor.WriteLine("Linea Anexada justo depués del Final de Archivo");
            varEscritor.Close();
            #endregion
        }
    }
}