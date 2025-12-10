#ifndef LIBCONSOLA_H
#define LIBCONSOLA_H
//librerias del programa
#include <stdio.h>
#include <stdlib.h>
#include <stdbool.h>
// protipos de funciones
void EscribirTexto(char* prmMensaje);
void SaltarLinea();
void EsperarTecla();
int LeerEntero();
void EstaNumeroEntre(int prmNumero,int prmTopinferior,int Topsuperior);
void EscribirSaltarLinea(char* prmMensaje);
void InsertarSeparador(char* prmCaracter,int prmLongitud);
int LeerEnteroConEtiqueta(int prmEntero);
void InsertarEncabezado(char* prmEncabezado);
void LimpiarPantalla();
char LeerCaracter();
void DeterminarPar(int prmEntero);
void DeterminarEdad();
void LeerVector(int prmVector[],char *prmEtiqueta,int prmLongitud);
int LeerVectorConTopes(char *prmEtiqueta,int prmLongitud,int prmTopinferior,int prmTopsuperior);
int LeerVectorSinRepetir(char *prmEtiqueta,int prmLongitud,int prmTopinferior,int prmTopsuperior,bool prmSinRepetir);
int LeerEnteroConTope(int prmTopinferior,int prmTopsuperior,char* prmEtiqueta);
int LeerVectorConLongitud(int prmVector[],int prmLongitud);
void ImprimirVector(int* prmVector,char* prmEtiqueta,int prmLongitud);
int LeerLongitudVector(int prmTopinferior,int prmTopsuperior);
void DeterminarPrimosVector(int prmVector[],char* prmEtiqueta,int prmLongitud);
#endif
