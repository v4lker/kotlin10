fun main() {
    val library = Library()
    val reader = Reader(library, library)
    val administrator = Administrator(library, library)

    administrator.addBook("Капитанская дочка", "Александр Пушкин")
    administrator.addBook("Белые ночи", "Фёдор Достоевский")

    println("Библиотека")
    while (true) {
        println("\n1. Читатель\n2. Администратор\n0. Выход")
        print("Выберите роль: ")
        when (readlnOrNull()?.trim()) {
            "1" -> borrowBook(reader)
            "2" -> addBook(administrator)
            "0", null -> return
            else -> println("Введите 1, 2 или 0.")
        }
    }
}

private fun borrowBook(reader: Reader) {
    showCatalog(reader)
    print("Введите номер книги, чтобы взять её напрокат, или нажмите Enter для возврата: ")
    val input = readlnOrNull()?.trim() ?: return
    if (input.isEmpty()) return

    val id = input.toIntOrNull()
    if (id == null || id <= 0) {
        println("Номер книги должен быть положительным целым числом.")
        return
    }

    val message = when (reader.borrowBook(id)) {
        BorrowResult.BORROWED -> "Книга выдана."
        BorrowResult.NOT_FOUND -> "Книга с таким номером не найдена."
        BorrowResult.ALREADY_BORROWED -> "Книга уже выдана."
    }
    println(message)
}

private fun addBook(administrator: Administrator) {
    showCatalog(administrator)
    print("Введите название новой книги или нажмите Enter для возврата: ")
    val title = readlnOrNull()?.trim() ?: return
    if (title.isEmpty()) return

    print("Введите автора: ")
    val author = readlnOrNull()?.trim() ?: return
    if (author.isEmpty()) {
        println("Укажите автора. Книга не добавлена.")
        return
    }

    val book = administrator.addBook(title, author)
    println("Книга «${book.title}» добавлена под номером ${book.id}.")
}

private fun showCatalog(catalog: Catalog) {
    println("\nКаталог")
    val books = catalog.books()
    if (books.isEmpty()) {
        println("Каталог пуст.")
        return
    }

    for (book in books) {
        val status = if (book.isAvailable) "доступна" else "выдана"
        println("${book.id}. ${book.title} — ${book.author} ($status)")
    }
}
