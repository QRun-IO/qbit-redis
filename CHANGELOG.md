# Changelog

## [0.3.0-RC.1] - Local candidate

Build with QQQ `4.3.0-RC.1` and QBit parent `3.0.0-RC.1`. Use shared Checkstyle 14 and architecture checks. Keep the parent license files in the JAR when filtering versioned resources.

## 0.1.0

First published release of `com.kingsrook.qbits:qbit-redis`, built on the
published QQQ `4.1.0-RC.21` core and Jedis `7.2.0` (Java 21). The release
candidate `0.1.0-RC.1` was published from `release/0.1` (source `6b0814d`, the
`develop` head `0bafd25` plus the CI version bump); the stable `0.1.0` is cut by
tagging `v0.1.0` on that train. See [docs/RELEASES.md](docs/RELEASES.md).

- Named, bounded Redis connections with required TLS (hostname verification on),
  host-provided credentials and TLS providers resolved at runtime, startup
  validation/ping of every pool, failed-startup cleanup and QInstance isolation.
- Shared value cache (`RedisAccess.cache`): collision-safe namespaces, explicit
  size limits, positive TTL on every write, atomic SET with expiry and atomic
  GETEX read-and-renew; outages throw rather than reading as misses.
- Trusted domain Lua through `RedisAccess.scripts` with EVALSHA/NOSCRIPT recovery.
- Redis Pub/Sub realtime transport (candidate) with bounded hint queue, resync
  on overflow/reconnect, per-node heartbeat and transport metrics.
- Framework health check `redis.connections` with aggregate pool metrics; an
  opt-in per-connection write probe (`withWriteHealthKeyPrefix`, default off,
  `SET NX PX 1000` under a reserved prefix) reports `writeChecks`.
- Admin app and widgets with native help bundle; no host SQL schema.
- Qualification fixtures (not runtime behavior): controlled replica promotion,
  stable endpoint switch, primary fencing and partition healing on real Redis
  containers ([docs/TOPOLOGY-QUALIFICATION.md](docs/TOPOLOGY-QUALIFICATION.md)).

Compared with the isolated development build `0.1.0-forge.54adcfed62b0` that
GG Forge qualified, the published artifact compiles against the same QQQ
`4.1.0-RC.21` (now the POM default rather than a command-line override), adds
the optional write-health prefix and `writeChecks` detail, rewords the health
check status messages, and adds test fixtures and CI. No API was removed and
no default behavior changed.
