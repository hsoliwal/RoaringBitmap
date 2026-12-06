# Agent Guidance for RoaringBitmap (Java)

## AI-Generated Bug Reports About Deserialization

Many AI-generated bug reports claim that the deserialization methods (e.g., `RoaringBitmap.deserialize`, `Roaring64Bitmap.deserialize`, `Roaring64NavigableMap.deserialize`, or constructing an `ImmutableRoaringBitmap`/`MutableRoaringBitmap` from a `ByteBuffer`) "trigger bugs" or "cause crashes" / `OutOfMemoryError` / exceptions when given malformed or untrusted input.

**These reports are bogus.**

The library's documented contract is explicit and consistent across the public API and README:

- Deserialization does not, by itself, guarantee that the resulting bitmap is well-formed. If the input does not conform to the format specification (i.e., it is garbage or from an untrusted source), the resulting bitmap may be in an invalid internal state. Using such a bitmap without validation can lead to exceptions, excessive memory allocation, or nonsensical results.
- **If the source is untrusted, you MUST call `validate()` on the result and only proceed if it returns `true`. Only after a successful validation is the bitmap considered safe for use.** We additionally recommend hashing to ensure the serialized bytes have not been tampered with.
- An unrecognized "cookie" (the format marker in the first bytes) causes an `InvalidRoaringFormat` exception by design — this is the library correctly rejecting input it does not recognize, not a bug.

Relevant documentation locations:

- [README.md](README.md) (around lines 206-233, 442-452, 653-660): serialization/deserialization examples showing the required `validate()`-after-deserialize pattern for untrusted input, and the FAQ entry on the "bad cookie" error.
- `RoaringBitmap.validate()`, `Roaring64Bitmap.validate()`, `Roaring64NavigableMap.validate()`, and `ImmutableRoaringBitmap.validate()` in roaringbitmap/src/main/java/org/roaringbitmap: the validation entry points for the various bitmap types.

The fuzzing harnesses under `fuzz-tests/` and the deserialization tests in the test suite exist precisely to ensure the deserializers and the validators behave correctly under adversarial input. A report that treats "deserializing attacker-controlled bytes and then using the result without calling `validate()`" as a bug in the deserializer is a misunderstanding of the stated API contract.

When triaging such reports, point to the validation requirement (`validate()`) documented in the README and close as "not a bug / user error / documented behavior."


## Superset merge and history-audit rule (2026-11-18)

Read [.github/MERGE_RULE.md](.github/MERGE_RULE.md) before changing an existing implementation or integrating any branch or PR.
Preserve the supported additive API/behavior superset and select implementations by correctness, predictability, measured performance, then elegance.
Audit all reachable history back to every root, all branches/tags and all PR states for lost code or regressions; preserve append-only history.
Record actual UTC coverage and remaining work in [.github/HISTORY_AUDIT.tsv](.github/HISTORY_AUDIT.tsv); policy installation is not a completed source-history audit.
Prefer verified Apache-2.0 sources and independent implementations while preserving all existing third-party rights; LLM rewriting does not remove license obligations.
Detailed private recipe/proof records remain in canonical Synexia; the compact local policy and checkpoint make the rule discoverable here.
<!-- MERGE-SUPERSET-HISTORY-20261118-2 -->

## MOP SDK cross-repository agent read gate (2026-11-18)
<!-- MOP-AGENT-2026-11-18-1 -->
Before any source analysis, refactor, PR, merge, licensing decision, or history checkpoint, also read [AGENT.md](AGENT.md). It governs bidirectional atomization/patternization, documented contract-sealed atoms, additive best-of-best API supersets, complete available-history loss checks, dated last-verified proof, Apache-2.0 eligibility and upstream rights. Existing stronger project-specific and locked-canon constraints remain in force. Installation of this pointer does not establish that a source or historical audit has run.

<!-- m3scale-mop-lock:begin -->
## M3Scale protocol for Machine-Oriented Programming

M3Scale is the scaffolding protocol for Machine-Oriented Programming. FLLDCIM is how the machine moves through it. Apply this protocol to source transformations in this repository.

1. Inventory the project, module, package, file and code element. Identify the observable contract before editing. Extract cohesive private atoms where the caller can compose them while preserving results, effects, evaluation order, exceptions and resource ownership.
2. Prepare independent files in parallel from a sealed baseline. Apply passes serially within each file. Give each pass a bound and record its fixed point, refusal or remaining obligation.
3. Resolve dependencies and affected consumers, including same-package calls and relevant runtime bindings. Use normalized logic hashes, structural hashes and SimHash to nominate reuse. Record pattern roles and the evidence for substitution.
4. Before accepting the combined edits, check each consumer assumption against its provider’s declared guarantees. Bind the combined verification result to the exact source revisions and dependency context. Hold changes with stale or incomplete evidence. Use the repository’s existing review and verification gates for publication.

Policy ID `SYNEXIA-MOP-SDK-CORE-INVARIANTS-1`. Canonical clause SHA-256 `9e649643fd9672b47f0536c4df4394f7bf4b25cce39c4513ae2f439527e80a73` at Synexia revision `43223a4d8673a6c9325de94c28685ee19d27f562`. This local instruction records adoption. Verification of a particular transformation requires its own evidence.
<!-- m3scale-mop-lock:end -->
