package `Exo 1`
import kotlinx.coroutines.*
suspend fun verifierDisponibilite() {
    println("Début de la vérification des ingrédients...")
    delay(2000L)
    println("Ingrédients vérifiés et disponibles.")
}
suspend fun preparerCommande() {
    println("Début de la préparation de la commande...")
    delay(5000L)
    println("Commande préparée avec succès.")
}
suspend fun livrerRepas() = withContext(Dispatchers.IO) {
    println("Début de la livraison du repas (sur Dispatchers.IO)...")
    delay(3000L)
    println("Repas livré au client.")
}
fun main() = runBlocking {
    println("Démarrage du processus de commande (Total attendu : 10 secondes)")

    // L'appel direct et séquentiel de fonctions 'suspend'
    // dans une coroutine assure l'ordre logique
    verifierDisponibilite() // Exécution : 0s à 2s
    preparerCommande()    // Exécution : 2s à 7s
    livrerRepas()         // Exécution : 7s à 10s

    println("Processus de commande terminé ")
}