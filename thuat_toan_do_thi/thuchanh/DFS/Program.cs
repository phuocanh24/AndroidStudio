using System;
using System.Collections.Generic;
using System.Linq;
using System.Text;
using System.Threading.Tasks;

namespace DFS
{
    internal class Program
    {
        class GraphDFS
        {
            static int n = 10;
            static List<int>[] adj = new List<int>[n + 1];
            static int[,] matrix = new int[n + 1, n + 1];
            static bool[] visited = new bool[n + 1];
            static List<int> path = new List<int>();

            static void Main()
            {
                InitGraph();
                BuildMatrix();

                Console.WriteLine("Ma tran ke:");
                PrintMatrix();

                Console.WriteLine("\nDFS tu dinh 1:");
                DFS(1);

                Console.WriteLine("\n\nMo phong DFS tung buoc:");
                Array.Clear(visited, 0, visited.Length);
                DFS_Step(1);

                Console.WriteLine("\n\nChu trinh bat dau tu dinh 1:");
                Array.Clear(visited, 0, visited.Length);
                FindCycle(1, 1);
            }

            static void InitGraph()
            {
                for (int i = 1; i <= n; i++) adj[i] = new List<int>();

                adj[1].AddRange(new[] { 2, 3 });
                adj[2].AddRange(new[] { 1, 4, 5 });
                adj[3].AddRange(new[] { 1, 6 });
                adj[4].AddRange(new[] { 2, 7 });
                adj[5].AddRange(new[] { 2, 7 });
                adj[6].AddRange(new[] { 3, 8 });
                adj[7].AddRange(new[] { 4, 5 });
                adj[8].AddRange(new[] { 6, 9 });
                adj[9].AddRange(new[] { 8, 10 });
                adj[10].Add(9);
            }

            static void BuildMatrix()
            {
                for (int i = 1; i <= n; i++)
                    foreach (int j in adj[i])
                        matrix[i, j] = 1;
            }

            static void PrintMatrix()
            {
                for (int i = 1; i <= n; i++)
                {
                    for (int j = 1; j <= n; j++)
                        Console.Write(matrix[i, j] + " ");
                    Console.WriteLine();
                }
            }

            static void DFS(int u)
            {
                visited[u] = true;
                Console.Write(u + " ");
                foreach (int v in adj[u])
                    if (!visited[v])
                        DFS(v);
            }

            static void DFS_Step(int u)
            {
                visited[u] = true;
                Console.WriteLine("Tham dinh: " + u);
                foreach (int v in adj[u])
                    if (!visited[v])
                        DFS_Step(v);
            }

            static bool FindCycle(int u, int start)
            {
                visited[u] = true;
                path.Add(u);

                foreach (int v in adj[u])
                {
                    if (v == start && path.Count > 2)
                    {
                        path.Add(start);
                        Console.WriteLine(string.Join(" -> ", path));
                        return true;
                    }
                    if (!visited[v])
                        if (FindCycle(v, start)) return true;
                }

                path.RemoveAt(path.Count - 1);
                visited[u] = false;
                return false;
            }
        }
    }
}
