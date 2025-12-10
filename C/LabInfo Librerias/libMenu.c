//Inclusion Cabecera del fuente
#include "libMenu.h"
#include "libColecciones.h"
#include "LibConsola.h"

void ImprimirMenu(){
	LimpiarPantalla();
	printf(atrVectorPropiedades[0]);
	for(int varItemDeMenu=1;varItemDeMenu<=atrNumeroItemsDeMenu; varItemDeMenu++){
		EscribirEntero(varItemDeMenu);
		EscribirSaltarLinea(atrVectorPropiedades[varItemDeMenu]);
		
	}	
}	
void DimensionarMenu(){
	atrVectorPropiedades=DimensionarArreglosCadenas(atrNumeroItemsDeMenu,atrLongitudTextoItemMenu);
}
