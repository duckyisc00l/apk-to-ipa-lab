// C++ part of the probe: exceptions, RTTI, std::string and std::vector (libc++ linked statically, as most apps do).
#include <string>
#include <vector>
#include <stdexcept>
#include <cstdio>
struct Shape { virtual ~Shape() {} virtual int sides() const = 0; };
struct Tri : Shape { int sides() const override { return 3; } };
static std::vector<std::string> make() { std::vector<std::string> v; for (int i = 0; i < 100; i++) v.push_back("item" + std::to_string(i)); return v; }
extern "C" int lx_probe_cxx(char *out, int n) {
  int pass = 0, total = 0, pos = 0;
  auto check = [&](const char *name, bool ok) { total++; pass += ok; pos += snprintf(out + pos, n - pos, "%s %s\n", ok ? "PASS" : "FAIL", name);
    printf("  (c++ step done: %s)\n", name); fflush(stdout); };
  printf("  (c++ start)\n"); fflush(stdout);
  auto v = make();
  check("std::vector<std::string>", v.size() == 100 && v[57] == "item57");
  Shape *s = new Tri; check("virtual call", s->sides() == 3);
  check("dynamic_cast (RTTI)", dynamic_cast<Tri *>(s) != nullptr); delete s;
  int caught = 0;
  try { throw std::runtime_error("boom"); } catch (const std::exception &e) { caught = std::string(e.what()) == "boom"; }
  check("throw and catch std::runtime_error", caught);
  caught = 0;
  try { v.at(1000); } catch (const std::out_of_range &) { caught = 1; }
  check("library-thrown std::out_of_range", caught);
  pos += snprintf(out + pos, n - pos, "probe c++: %d of %d passed\n", pass, total);
  return pass * 1000 + total;
}
