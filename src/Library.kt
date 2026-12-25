data class Book(val id: Int, val title: String, val author: String, val isAvailable: Boolean = true)

enum class BorrowResult {
    BORROWED,
    NOT_FOUND,
    ALREADY_BORROWED
}

interface Catalog {
    fun books(): List<Book>
}

interface Borrowing {
    fun borrowBook(id: Int): BorrowResult
}

interface CatalogEditing {
    fun addBook(title: String, author: String): Book
}

class Reader(catalog: Catalog, borrowing: Borrowing) : Catalog by catalog, Borrowing by borrowing

class Administrator(catalog: Catalog, editing: CatalogEditing) : Catalog by catalog, CatalogEditing by editing

class Library : Catalog, Borrowing, CatalogEditing {
    private val catalog = mutableMapOf<Int, Book>()
    private var nextBookId = 1

    override fun books(): List<Book> = catalog.values.toList()

    override fun addBook(title: String, author: String): Book {
        require(title.isNotBlank() && author.isNotBlank())

        val book = Book(nextBookId++, title.trim(), author.trim())
        catalog[book.id] = book
        return book
    }

    override fun borrowBook(id: Int): BorrowResult {
        val book = catalog[id] ?: return BorrowResult.NOT_FOUND
        if (!book.isAvailable) return BorrowResult.ALREADY_BORROWED

        catalog[id] = book.copy(isAvailable = false)
        return BorrowResult.BORROWED
    }
}
