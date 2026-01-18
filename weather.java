// == WEATHER STATION

static class WeatherStation {

Sensor t = new TemperatureSensor();

Sensor h = new HumiditySensor();

Sensor p = new PressureSensor();

Sensor w = new WindSensor();

WeatherSnapshot capture() {

return new WeatherSnapshot(
t.read(), h.read(), p.read(), w.read(), LocalDateTime.now()
);

}

}

// ==

// ==== HISTORICAL DATA =====

static class HistoricalDataStore {

List<WeatherSnapshot> data = new ArrayList<>();

void add(WeatherSnapshot s) {

data.add(s);

}

List<WeatherSnapshot> recent(int n) {

return data.subList(Math.max(0, data.size() - n), data.size());

}

}
========== STATISTICS
======

static class StatisticalModels {

static double avg(List<Double> list) {

double s = 0;

for (double d : list) s += d;

return list.size() == 0 ? 0 : s / list.size();

}

}

// FORECAST ENGINE

static class ForecastEngine {

String forecast(List<WeatherSnapshot> data) {

if (data.size() < 5) return "Not enough data for forecast";

WeatherSnapshot last = data.get(data.size() - 1);

WeatherSnapshot prev = data.get(data.size() - 3);

if (last.pressure < prev.pressure && last.humidity > 75 && last.wind > 25)

return "Storm or heavy rain expected";

if (last.temp > 35)

return "Heatwave warning";

if (last.temp < 12)

return "Cold wave conditions";

return "Weather likely to remain stable";

}

}
if (last.temp < 12)

return "Cold wave conditions";

return "Weather likely to remain stable";

}

// ===================== CLIMATE TREND =====================

static class ClimateTrendAnalyzer {

String analyze(List<WeatherSnapshot> data) {

List<Double> temps = new ArrayList<>();

for (WeatherSnapshot s : data) temps.add(s.temp);

double avg = StatisticalModels.avg(temps);

if (avg > 30) return "Long-term warming trend";

if (avg < 18) return "Long-term cooling trend";

return "Stable climate pattern";

}

}

// ===================== EXTREME WEATHER =====================

static class ExtremeWeatherDetector {

boolean isExtreme(WeatherSnapshot s) {

return s.temp > 38 || s.wind > 32 || s.pressure < 985;

}

}
// ==

= ALERT ENGINE

static class AlertEngine {

void check(WeatherSnapshot s) {

if (s.temp > 38) System.out.println("ALERT: Extreme heat");

if (s.wind > 30) System.out.println("ALERT: High wind");

if (s.pressure < 985) System.out.println("ALERT: Possible storm");

}

}

// ==

=== SIMULATION ENGINE

static class SimulationEngine {

WeatherStation ws;

HistoricalDataStore store;

SimulationEngine(WeatherStation ws, HistoricalDataStore store) {

this.ws = ws;

this.store = store;

}

}
for (int i = 0; i < steps; i++) {

WeatherSnapshot s = ws.capture();

store.add(s);

System.out.println(s);

}

}

}

// ===

======= REPORT ========

static class ReportGenerator {

void generate(List<WeatherSnapshot> data) {

List<Double> temps = new ArrayList<>();

for (WeatherSnapshot s : data) temps.add(s.temp);

System.out.println("Average Temperature: " + StatisticalModels.avg(temps));

System.out.println("Total Records: " + data.size());

}

}

//

DASHBOARD

static class Dashboard {

void show(HistoricalDataStore store) {

System.out.println("Total Weather Records: " + store.data.size());

if (!store.data.isEmpty())

System.out.println("Latest: " + store.data.get(store.data.size() - 1));

}

}
//

// AUDIT

static class SystemAudit {

List<String> logs = new ArrayList<>();

void log(String msg) {

logs.add(LocalDateTime.now() + " " + msg);

}

void view() {

for (String s : logs) System.out.println(s);

}

}
//

// AUDIT

static class SystemAudit {

List<String> logs = new ArrayList<>();

void log(String msg) {

logs.add(LocalDateTime.now() + " " + msg);

}

void view() {

for (String s : logs) System.out.println(s);

}

}
//

// ===== DEMO DATA ======

static void loadDemoData(HistoricalDataStore store) {

for (int d = 5; d >= 1; d--) {

for (int h = 0; h < 4; h++) {

store.add(new WeatherSnapshot(

24 + rand.nextDouble() * 6,
60 + rand.nextDouble() * 20,
995 + rand.nextDouble() * 15,
10 + rand.nextDouble() * 20,
LocalDateTime.now().minusDays(d).plusHours(h * 6)

));

}

}

}

// ====================== USER INTERACTION ====================

public static void main(String[] args) {

WeatherStation station = new WeatherStation();

HistoricalDataStore store = new HistoricalDataStore();

ForecastEngine forecast = new ForecastEngine();

ClimateTrendAnalyzer climate = new ClimateTrendAnalyzer();

ExtremeWeatherDetector extreme = new ExtremeWeatherDetector();

AlertEngine alert = new AlertEngine();

SimulationEngine sim = new SimulationEngine(station, store);

ReportGenerator report = new ReportGenerator();

}
Dashboard dash = new Dashboard();

SystemAudit audit = new SystemAudit();

loadDemoData(store);

while (true) {

System.out.println(
"\n1.Simulate New Data\n2.Forecast\n3.Climate Trend\n4.Report\n5.Dashboard\n6.View Records\n7.Exit"
);

int ch = sc.nextInt();

switch (ch) {

case 1:

System.out.print("Steps: ");

int n = sc.nextInt();

sim.simulate(n);

audit.log("Simulation run: " + n);

break;

case 2:

System.out.println(forecast.forecast(store.data));

break;

case 3:

System.out.println(climate.analyze(store.data));

break;

case 4:

report.generate(store.data);

break;

case 5:

dash.show(store);

break;

case 6:

for (WeatherSnapshot s : store.data) System.out.println(s);

break;

case 7:

audit.view();

return;
