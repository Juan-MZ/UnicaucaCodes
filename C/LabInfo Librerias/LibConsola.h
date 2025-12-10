#ifndef LIBCONSOLA_H
#define LIBCONSOLA_H
//librerias del programa
#include <stdio.h>
#include <stdlib.h>
#include <stdbool.h>
#include "LibColecciones.h"
#include "LibMenu.h"
//Herramientas Globales
#define T 1007
int VarValidacion;
int VarLongitud;
int VarVector[T];
int VarFilas;
int VarColumnas;
int VarMatriz[T][T];
//ENCABEZADOS
//Herramientas Basicas
void EscribirTexto(char* prmMensaje);
void SaltarLinea();
void EsperarTecla();
void EscribirSaltarLinea(char* prmMensaje);
void EscribirEntero(int prmValor);
void InsertarSeparador(char* prmCaracter,int prmLongitud);
void InsertarEncabezado(char* prmEncabezado);
void MensajeEmergente(char* prmTitulo, char* prmMensaje);
void LimpiarPantalla();
//Leer Variables
int LeerEntero();
int LeerEnteroConTope(int prmTopinferior,int prmTopsuperior,char* prmEtiqueta);
char LeerCaracter();
void LeerCadena(int prmLongitud,char prmCadena[]);
//Determinar enteros
void EstaNumeroEntre(int prmNumero,int prmTopinferior,int prmTopsuperior);
void DeterminarPar(int prmEntero);
void DeterminarEdad();
//Vectores
void LeerVector(int prmVector[],char *prmEtiqueta,int prmLongitud);
int LeerVectorConTopes(char *prmEtiqueta,int prmLongitud,int prmTopinferior,int prmTopsuperior);
int LeerVectorSinRepetir(char *prmEtiqueta,int prmLongitud,int prmTopinferior,int prmTopsuperior,bool prmSinRepetir);
int LeerVectorConLongitud(int prmVector[],int prmLongitud);
void ImprimirVector(int prmVector[],char* prmEtiqueta,int prmLongitud);
int LeerLongitudVector(int prmTopinferior,int prmTopsuperior);
void DeterminarPrimosVector(int prmVector[],char* prmEtiqueta,int prmLongitud);
//Matrices
void LeerMatriz(int prmMatriz[][T],int prmFilas, int prmColumnas);
void LeerMatrizConTopes(char* prmEtiqueta,int prmFilas,int prmColumnas,int prmTopinferior,int prmTopsuperior);
void LeerMatrizSinRepetir(char *prmEtiqueta,int prmFilas,int prmColumnas,int prmTopinferior,int prmTopsuperior,bool prmSinRepetir);
void MostrarMatriz(int prmMatriz[][T],int prmFilas, int prmColumnas);
void llenadoAutomatico(int prmMatriz[][T],int prmFilas, int prmColumnas);
void llenadoReAutomatico(int prmMatriz[][T],int prmFilas, int prmColumnas);
#endif
