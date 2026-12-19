# dbus-kotlin

### D-Bus for Kotlin

Thin Kotlin helpers over [dbus-java](https://github.com/hypfvieh/dbus-java) 3.x (JVM only). Not published anywhere now.

- `dbus-kotlin`: the helpers
- `dbus-generated`: Java interfaces generated from D-Bus introspection

The integration tests talk to the real bus and change the system (wifi, monitors), so they are skipped by default.
To run them: `DBUS_INTEGRATION_TESTS=true`.

Possible next steps (like moving to sdbus-kotlin): [docs/research/2026-09-dbus-options.md](docs/research/2026-09-dbus-options.md)
