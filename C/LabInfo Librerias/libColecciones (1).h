#ifndef LIBCOLECCIONES_H
#define LIBCOLECCIONES_H

//Prototipos de lenguajes
#include<stdlib.h>
#include<stdbool.h>

//Prototipos de funciones
int* DimensionarVectorEnteros(int prmCapacidad);
char** DimensionarArreglosCadenas(int prmNumeroCadenas, int prmLongitudCadena);
void InicializarVector(int prmVector[], int prmCapacidad, int prmValorNulo);
bool Agregar(int prmItem, int prmVector[], int prmLongitud, int prmValorNulo);
bool Extraer(int prmItem, int prmVector[], int prmCapacidad, int prmValorNulo);
#endif
