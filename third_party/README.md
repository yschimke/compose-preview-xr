# Vendored single-header dependencies

These are checked in (small, header-only, permissive) so the build needs only
the Filament SDK fetched at build time.

| file | source | version | license |
|------|--------|---------|---------|
| `json.hpp` | [nlohmann/json](https://github.com/nlohmann/json) | v3.12.0 | MIT |
| `stb_image.h` | [nothings/stb](https://github.com/nothings/stb) | v2.34 (`1da9ade1e6`) | MIT / public domain |
| `stb_image_write.h` | [nothings/stb](https://github.com/nothings/stb) | v1.19 (`6b5799bae8`) | MIT / public domain |

Each file carries its own license text inline. `json.hpp` must be included
before any Filament header: `utils/debug.h` defines an `assert_invariant` macro
that otherwise clobbers `nlohmann::json`'s member function of the same name.
