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

## Splitting a book

Right-click a lectern with a blank book on it while holding an **enchanted book with several enchantments**, and one comes off onto a book of its own: the one listed at the top of the book's tooltip. The rest stay on the book in your hand. One blank book makes one new book, so a book of four comes apart in three goes. A book with only one enchantment has nothing to split, and the lectern leaves it alone.

A book carrying a **curse** does not split. Splitting would let Mending walk away from the Binding it came with, which is the laundering the lectern refuses for items too; the grindstone is still there for a cursed book you would rather be rid of.

## Reading enchantments

Right-click an **empty** lectern holding an enchanted item or an enchanted book, and it prints what is on it to your chat. Nothing is consumed and nothing changes: a lectern is where you read things.

```
Diamond Pickaxe
  Efficiency IV · level IV of V
      Mine blocks faster.
  Fortune II · level II of III · not with Silk Touch
      More drops from blocks that scatter what they hold, like ores and gravel.
  Curse of Vanishing · maxed · a curse, and stays put
      The item disappears when you die.
```

Each enchantment gets the facts the game knows (how near the ceiling the level is, what it refuses to sit beside, whether it is treasure or a curse), and then a line of plain English saying what it actually does.

## Details

**The book has to be blank.** A written book on a lectern is one somebody set up to be read, and a book and quill with pages in it is a draft. Consuming either because the reader happened to be holding an enchanted pickaxe would destroy something to do a favour nobody asked for, so both are left alone and open normally. A blank book on a lectern has no other use, which is what makes acting on one safe.

**Curses stay.** Binding and Vanishing do not transfer and do not come off, the same exception the grindstone makes. A lectern that laundered them would leave them as drawbacks anybody could remove for the price of a book. An item carrying nothing but curses is left alone entirely, and the book is not spent.

**The prior-work penalty is cleared**, as the grindstone clears it. It is a tax on the enchanting that just left; carrying it on a bare item would make a stripped tool quietly more expensive to work than a fresh one.

**A stripped item goes back on the enchanting table** like a fresh one. Items stripped by version 1.0 could not; right-click any lectern holding one and it is set right, for nothing.

**Everything moves at once.** All the item's enchantments go onto one book, rather than one at a time. Split the book afterwards to take them apart.

The cost is a book and quill: a workbench price rather than an altar one. No levels.

## For server owners

### Installing

Server-side only, with [Fabric API](https://modrinth.com/mod/fabric-api): a vanilla lectern holding a vanilla book hands back a vanilla enchanted book, so players need nothing installed. Singleplayer works too.

### Development

Installing, and writing a description for an enchantment of your own, are in [DEVELOPMENT.md](DEVELOPMENT.md).

### License

MIT, see [LICENSE](LICENSE).
