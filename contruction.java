using System;
using System.Collections.Generic;

namespace ConstructionSiteAttendance
{
    
    class Worker
    {
        public int WorkerId { get; }
        public string Name { get; }
        private List<AttendanceLog> attendanceLogs;

        public Worker(int id, string name)
        {
            WorkerId = id;
            Name = name;
            attendanceLogs = new List<AttendanceLog>();
        }

        public void LogAttendance(DateTime date, string shift)
        {
            attendanceLogs.Add(new AttendanceLog(date, this, shift));
        }

        public List<AttendanceLog> GetAttendanceLogs() => attendanceLogs;
    }

  
    class AttendanceLog
    {
        public DateTime Date { get; }
        public Worker Worker { get; }
        public string Shift { get; }

        public AttendanceLog(DateTime date, Worker worker, string shift)
        {
            Date = date;
            Worker = worker;
            Shift = shift;
        }
    }

    
    class SiteAttendance
    {
        private Dictionary<int, Worker> workers = new();

        public void RegisterWorker(int id, string name)
        {
            if (!workers.ContainsKey(id))
            {
                workers[id] = new Worker(id, name);
                Console.WriteLine($"Worker registered: {name}");
            }
            else
            {
                Console.WriteLine("Worker already registered.");
            }
        }

        public void AutoLogAttendance(int workerId, string shift)
        {
            if (workers.TryGetValue(workerId, out var worker))
            {
                DateTime now = DateTime.Now;
                worker.LogAttendance(now, shift);
                Console.WriteLine($"Attendance logged for {worker.Name} on {now}");
            }
            else
            {
                Console.WriteLine("Worker ID not found.");
            }
        }

        public void ShowAllAttendanceReports()
        {
            Console.WriteLine("\n--- ATTENDANCE REPORT ---");
            foreach (var worker in workers.Values)
            {
                Console.WriteLine($"Worker: {worker.Name}");
                foreach (var log in worker.GetAttendanceLogs())
                {
                    Console.WriteLine($"  - {log.Date} | Shift: {log.Shift}");
                }
            }
        }
    }

    
    class Program
    {
        static void Main(string[] args)
        {
            SiteAttendance site = new SiteAttendance();

            // Register workers
            site.RegisterWorker(1, "John Doe");
            site.RegisterWorker(2, "Jane Smith");

            // Simulate auto-attendance logging
            site.AutoLogAttendance(1, "Morning");
            site.AutoLogAttendance(2, "Evening");
            site.AutoLogAttendance(1, "Evening");

            // Show reports
            site.ShowAllAttendanceReports();

            Console.WriteLine("\nPress any key to exit...");
            Console.ReadKey();
        }
    }
}
