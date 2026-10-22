import kotlinx.coroutines.*

// Hands-on 1 (Solusi): Coroutines Dasar — Eksekusi Paralel dengan async/await

suspend fun fetchUserProfile(userId: String): String {
    delay(1000)
    return "User: John Doe ($userId)"
}

suspend fun fetchUserPosts(userId: String): List<String> {
    delay(800)
    return listOf("Post 1", "Post 2", "Post 3")
}

fun main() = runBlocking {
    val startTime = System.currentTimeMillis()

    // Memulai kedua coroutine secara bersamaan sebelum memanggil await()
    val profileDeferred = async { fetchUserProfile("123") }
    val postsDeferred = async { fetchUserPosts("123") }

    val profile = profileDeferred.await()
    val posts = postsDeferred.await()

    println(profile)
    println("Posts: $posts")

    val endTime = System.currentTimeMillis()
    println("Waktu: ${endTime - startTime}ms")
}
