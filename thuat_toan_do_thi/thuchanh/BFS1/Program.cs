using System;
using System.Collections.Generic;
using System.IO;
using System.Linq;
using System.Text;
using System.Threading.Tasks;

namespace BFS1
{
    internal class Program
    {
        class Graph
        {
            // Danh sách đỉnh
            static int[] vertices = { 3, 6, 8, 11, 14, 17, 21, 24, 27, 31 };
            static int n = 10; // Số đỉnh

            // 2. DANH SÁCH KỀ
            static Dictionary<int, List<int>> adjList = new Dictionary<int, List<int>>();

            // 3. MA TRẬN KỀ
            static int[,] adjacencyMatrix = new int[10, 10];

            static void Main()
            {
                Console.OutputEncoding = System.Text.Encoding.UTF8;

                // Khởi tạo danh sách kề
                InitializeAdjacencyList();

                // Chuyển đổi danh sách cạnh sang danh sách kề
                BuildAdjacencyList();

                Console.WriteLine("=== BÀI TẬP ĐỒ THỊ ===\n");

                // 2. In danh sách kề
                Console.WriteLine("2. DANH SÁCH KỀ:");
                PrintAdjacencyList();

                // 3. Nhập ma trận kề
                Console.WriteLine("\n3. MA TRẬN KỀ:");
                InputAdjacencyMatrix();
                PrintAdjacencyMatrix();

                // 4. Ghi và đọc ma trận kề từ file
                Console.WriteLine("\n4. GHI/ĐỌC MA TRẬN KỀ TỪ FILE:");


                // 5-6. Thực hiện BFS
                Console.WriteLine("\n5-6. THỰC HIỆN BFS TỪ ĐỈNH 11:");
                BFS(11);

                // 7. Tìm đường đi ngắn nhất
                Console.WriteLine("\n7. ĐƯỜNG ĐI NGẮN NHẤT TỪ 11 ĐỀN 31:");
                FindShortestPath(11, 31);


            }

            // Khởi tạo danh sách kề rỗng
            static void InitializeAdjacencyList()
            {
                foreach (int v in vertices)
                {
                    adjList[v] = new List<int>();
                }
            }

            // 2. Chuyển danh sách cạnh → danh sách kề
            static void BuildAdjacencyList()
            {
                int[,] edges = {
            {11, 3}, {11, 14}, {3, 6}, {6, 8}, {14, 17},
            {14, 21}, {8, 24}, {17, 27}, {21, 31}, {6, 14}
        };

                for (int i = 0; i < edges.GetLength(0); i++)
                {
                    int u = edges[i, 0];
                    int v = edges[i, 1];

                    // Đồ thị vô hướng: thêm cạnh 2 chiều
                    adjList[u].Add(v);
                    adjList[v].Add(u);
                }

                // Sắp xếp danh sách kề
                foreach (var key in adjList.Keys.ToList())
                {
                    adjList[key].Sort();
                }
            }

            // In danh sách kề
            static void PrintAdjacencyList()
            {
                foreach (int v in vertices)
                {
                    Console.Write($"Đỉnh {v}: ");
                    foreach (int neighbor in adjList[v])
                    {
                        Console.Write($"{neighbor} ");
                    }
                    Console.WriteLine();
                }
            }

            // 3. Nhập ma trận kề từ danh sách kề
            static void InputAdjacencyMatrix()
            {
                // Khởi tạo ma trận = 0
                for (int i = 0; i < n; i++)
                    for (int j = 0; j < n; j++)
                        adjacencyMatrix[i, j] = 0;

                // Điền ma trận dựa trên danh sách kề
                for (int i = 0; i < n; i++)
                {
                    int vertex = vertices[i];
                    foreach (int neighbor in adjList[vertex])
                    {
                        int j = Array.IndexOf(vertices, neighbor);
                        adjacencyMatrix[i, j] = 1;
                    }
                }
            }

            // In ma trận kề
            static void PrintAdjacencyMatrix()
            {
                Console.Write("     ");
                foreach (int v in vertices)
                    Console.Write($"{v,3} ");
                Console.WriteLine();

                for (int i = 0; i < n; i++)
                {
                    Console.Write($"{vertices[i],3}: ");
                    for (int j = 0; j < n; j++)
                    {
                        Console.Write($"{adjacencyMatrix[i, j],3} ");
                    }
                    Console.WriteLine();
                }
            }

            // 4. Ghi ma trận kề vào file
            static void WriteMatrixToFile(string filename)
            {
                try
                {
                    using (StreamWriter writer = new StreamWriter(filename))
                    {
                        writer.WriteLine(n); // Số đỉnh

                        // Ghi danh sách đỉnh
                        foreach (int v in vertices)
                            writer.Write($"{v} ");
                        writer.WriteLine();

                        // Ghi ma trận kề
                        for (int i = 0; i < n; i++)
                        {
                            for (int j = 0; j < n; j++)
                            {
                                writer.Write($"{adjacencyMatrix[i, j]} ");
                            }
                            writer.WriteLine();
                        }
                    }
                    Console.WriteLine($" Đã ghi ma trận vào file '{filename}'");
                }
                catch (Exception ex)
                {
                    Console.WriteLine($"Lỗi ghi file: {ex.Message}");
                }
            }

            // 4. Đọc ma trận kề từ file
            static void ReadMatrixFromFile(string filename)
            {
                try
                {
                    using (StreamReader reader = new StreamReader(filename))
                    {
                        int size = int.Parse(reader.ReadLine());

                        // Đọc danh sách đỉnh
                        string[] vertexLine = reader.ReadLine().Split(new[] { ' ' }, StringSplitOptions.RemoveEmptyEntries);

                        // Đọc ma trận
                        int[,] matrix = new int[size, size];
                        for (int i = 0; i < size; i++)
                        {
                            string[] values = reader.ReadLine().Split(new[] { ' ' }, StringSplitOptions.RemoveEmptyEntries);
                            for (int j = 0; j < size; j++)
                            {
                                matrix[i, j] = int.Parse(values[j]);
                            }
                        }
                    }
                    Console.WriteLine($" Đã đọc ma trận từ file '{filename}'");
                }
                catch (Exception ex)
                {
                    Console.WriteLine($"Lỗi đọc file: {ex.Message}");
                }
            }

            // 5-6. Thuật toán BFS với ghi lại từng bước
            static void BFS(int start)
            {
                HashSet<int> visited = new HashSet<int>();
                Queue<int> queue = new Queue<int>();
                List<int> traversalOrder = new List<int>();

                queue.Enqueue(start);
                visited.Add(start);


                int step = 1;

                while (queue.Count > 0)
                {
                    int current = queue.Dequeue();
                    traversalOrder.Add(current);

                    // Hiển thị trạng thái
                    string queueState = queue.Count > 0 ? string.Join(", ", queue) : "rỗng";
                    string visitedState = string.Join(", ", traversalOrder);



                    // Duyệt các đỉnh kề
                    foreach (int neighbor in adjList[current])
                    {
                        if (!visited.Contains(neighbor))
                        {
                            visited.Add(neighbor);
                            queue.Enqueue(neighbor);
                        }
                    }

                    step++;
                }

                Console.WriteLine("\nThứ tự duyệt BFS: " + string.Join(" → ", traversalOrder));
            }

            // 7. Tìm đường đi ngắn nhất bằng BFS
            static void FindShortestPath(int start, int end)
            {
                HashSet<int> visited = new HashSet<int>();
                Queue<int> queue = new Queue<int>();
                Dictionary<int, int> parent = new Dictionary<int, int>();
                Dictionary<int, int> distance = new Dictionary<int, int>();

                queue.Enqueue(start);
                visited.Add(start);
                parent[start] = -1;
                distance[start] = 0;

                bool found = false;

                while (queue.Count > 0 && !found)
                {
                    int current = queue.Dequeue();

                    if (current == end)
                    {
                        found = true;
                        break;
                    }

                    foreach (int neighbor in adjList[current])
                    {
                        if (!visited.Contains(neighbor))
                        {
                            visited.Add(neighbor);
                            queue.Enqueue(neighbor);
                            parent[neighbor] = current;
                            distance[neighbor] = distance[current] + 1;
                        }
                    }
                }

                if (found)
                {
                    // Truy vết đường đi
                    List<int> path = new List<int>();
                    int node = end;

                    while (node != -1)
                    {
                        path.Add(node);
                        node = parent[node];
                    }

                    path.Reverse();

                    Console.WriteLine($"Đường đi ngắn nhất từ {start} đến {end}:");
                    Console.WriteLine("  " + string.Join(" → ", path));
                    Console.WriteLine($"Độ dài đường đi: {distance[end]} cạnh");
                }
                else
                {
                    Console.WriteLine($"Không tìm thấy đường đi từ {start} đến {end}");
                }
            }
        }
    }
}

