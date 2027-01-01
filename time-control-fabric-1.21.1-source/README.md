# Time Control (Fabric 1.21.1)

This source project registers a Time Core item, its shaped crafting recipe, and the four default client keybinds:
- Z: Freeze Time
- X: Slow Motion
- C: Fast Forward
- V: Return to Normal

## Time Core recipe

`C B C`
`C E C`
`D N D`

C = Clock, B = Beacon, E = Elytra, D = Diamond Block, N = Netherite Block.

**Important:** This is an initial source scaffold. The recipe, item, and keybind registration are included, but the server-authoritative time simulation and Time Core possession/activation checks are not implemented yet. Do not treat a successful build as proof that the time effects work. The GitHub Actions workflow builds the project and uploads its JAR.
