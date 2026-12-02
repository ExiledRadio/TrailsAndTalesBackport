# Stripped logs for hanging signs (stream H)

Hanging signs of the six vanilla woods are made from Backport Core's stripped logs and wood (Core 1.5.1 owns them
as shared blocks, in every game).

## History

*   1.0.x: package `woodcopy` registered copies of the stripped logs (V&P's names, in this mod's namespace) when
    neither Village & Pillage nor Update Aquatic was installed.
*   1.0.7: Core 1.5.1 supplies them; the copies stopped registering, and Core's `CopyRemapping` turns a world's
    `trailsandtalesbackport:stripped_*` blocks and items into Core's.
*   1.1.0: the dead `woodcopy` package, its assets, lang keys and `tools/woodcopy` are removed. The remap is Core's,
    so old worlds are unaffected.

## How it works

*   `HangingWood.log()`: Village & Pillage's stripped log, else Update Aquatic's, else Backport Core's.
*   Self-test `strippedlogs`: hanging signs use Core's logs, Core owns them, no copies of our own, and a world's
    copies become Core's.
