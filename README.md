# Disenchanting Lectern

<a href="https://fatlard1993.github.io/ender-index/mod/github/fatlard1993/disenchanting-lectern"><img src="https://fatlard1993.github.io/ender-index/badge.svg" alt="Get it on ender index"></a>

Pull the enchantments off an item and into a book, at a lectern.

![A lectern holding an open blank book in front of a wall of bookshelves, with an enchanted book and a plain diamond pickaxe in item frames on the shelves behind it](screenshots/lectern.jpg)

No new block, no new item, no screen: a vanilla lectern and a blank book.

## How

1. Put a **blank book and quill** on a lectern.
2. Right-click the lectern holding an **enchanted item**.

The item comes back clean in your hand, an enchanted book carrying its enchantments pops off the lectern, and the blank book is spent making it.

This is the step vanilla is missing between the grindstone and the anvil. The grindstone takes enchantments off and destroys them; the anvil puts books on. There is no way to get one back *off* an item you would rather not keep, so a good enchantment on the wrong tool is stuck there.

## Also at the lectern

- **Splitting a book**: hold an enchanted book with several enchantments to a lectern with a blank book on it, and one comes off onto a book of its own.
- **Reading enchantments**: right-click an empty lectern holding an enchanted item or an enchanted book, and it prints what is on it to your chat.
- **Curses stay.** Binding and Vanishing do not transfer and do not come off, the same exception the grindstone makes.
- The cost is a book and quill: a workbench price rather than an altar one. No levels.

## Learn more

- [Splitting a book](docs/splitting.md): which enchantment comes off, and why a cursed book does not split.
- [Reading enchantments](docs/reading.md): what the lectern tells you about each enchantment, with an example.
- [Details](docs/details.md): why the book has to be blank, curses, the prior-work penalty, and the enchanting table.

## For server owners

### Installing

Server-side only, with [Fabric API](https://modrinth.com/mod/fabric-api): a vanilla lectern holding a vanilla book hands back a vanilla enchanted book, so players need nothing installed. Singleplayer works too.

### Development

Installing, and writing a description for an enchantment of your own, are in [DEVELOPMENT.md](DEVELOPMENT.md).

### License

MIT, see [LICENSE](LICENSE).
