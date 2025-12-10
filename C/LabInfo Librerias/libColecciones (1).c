#include "libColecciones.h"

int* DimensionarVectorEnteros(int prmCapacidad){
	return malloc(prmCapacidad*sizeof(int));
}
char** DimensionarArreglosCadenas(int prmNumeroCadenas,int prmLongitudCadena){
	char** varArregloCadenas=malloc(prmNumeroCadenas*sizeof(char*));
	for(int varIndice=0;varIndice<=prmNumeroCadenas;varIndice++)
		varArregloCadenas[varIndice]=(char*)malloc(prmLongitudCadena);
	return varArregloCadenas;}

void InicializarVector(int prmVector[], int prmCapacidad, int prmValorNulo){
	for(int varIndice=0; varIndice<prmCapacidad; varIndice++)
		prmVector[varIndice]=prmValorNulo;
}	
bool Agregar(int prmItem, int prmVector[], int prmLongitud, int prmValorNulo){
	for(int varIndice=0;varIndice<prmLongitud;varIndice++){
		if(prmVector[varIndice]==prmValorNulo){
		prmVector[varIndice]=prmItem;
		return true;
		}
	}	
	return false;
}	
bool Extraer(int prmItem, int prmVector[], int prmCapacidad, int prmValorNulo){

	return false;
}	
