/*
    Given an array of integers your solution should find the smallest integer.
    Given [34, 15, 88, 2] your solution will return 2
*/

/*
 * DEFINIZIONE DI FUNZIONE IN GROOVY (def)
 *
 * --> In Groovy, "def" è la parola chiave per dichiarare una
 *   variabile o un metodo senza specificare un tipo esplicito.
 *   Il tipo viene inferito dinamicamente a runtime.
 *
 * --> def findSmallest(arr) dichiara una funzione che:
 *   - accetta un parametro "arr" (anch'esso tipizzato dinamicamente)
 *   - restituisce implicitamente l'ultima espressione valutata
 *     nel corpo del metodo (nessun "return" obbligatorio)
 *
 * --> arr.min() è un metodo della GDK (Groovy Development Kit)
 *   aggiunto da Groovy alle Collection Java.
 *   Itera su tutti gli elementi e restituisce il più piccolo.
 *   Complessità: O(n)
 *
 * Equivalente Java (molto più verboso):
 *   int findSmallest(int[] arr) {
 *       int min = arr[0];
 *       for (int x : arr) if (x < min) min = x;
 *       return min;
 *   }
 ***************************************************************/
def findSmallest(arr) {
    arr.min()
}

println "Primo test: risultato atteso 2"
println findSmallest([34, 15, 88, 2])     // 2

println "Secondo test: risultato atteso -345"
println findSmallest([34, -345, -1, 100]) // -345

//RETURN non obbligatorio 