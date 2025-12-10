# Dependancy Injection Using ObjectProvider, Scoped Proxy, @Lookup
- [x]  Understanding the Core Problem
- [x] Solution #1: ObjectProvider
- [x] Solution #2: Scoped Proxy
- [x] Solution #3: @Lookup Method Injection




**What is ObjectProvider?**

**ObjectProvider is a special Spring injection mechanism that lets you fetch a bean lazily, safely, and dynamically at runtime.**





A **Scoped Proxy** is a Spring-generated proxy object used when a bean’s scope is **shorter-lived** (prototype, request, session) but is injected into a **longer-lived bean** (like a singleton).

A scoped proxy allows Spring to inject a _proxy object_ into the singleton — **not the actual prototype or request bean**.





#  **When to Use Which **
### ✔ **Use ObjectProvider when:**
- You want full control
- You want readable code
- You want to fetch beans manually when needed
- You don’t want proxies involved
### ✔ **Use Scoped Proxy when:**
- You want the easiest solution with **no code change** in singleton
- You want prototype/request/session scoped beans to “just work”
- You prefer DI purity over method overrides
### ✔ **Use @Lookup when:**
- You want a clean **factory-like method**
- You want Spring to generate method code for you
- You want new instance per call without using provider
