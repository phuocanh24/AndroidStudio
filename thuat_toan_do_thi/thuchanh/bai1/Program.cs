using System;
using System.Collections.Generic;
using System.Linq;
using System.Text;
using System.Threading.Tasks;
using System.IO;

namespace bai1
{
    internal class Program
    {
        static void BFS(int start, int[,] matrix, int n)
        {
            bool[] visited = new bool[n];
            Queue<int> q = new Queue<int>();
            q.Enqueue(start);
            visited[start] = true;

            while (q.Count > 0)
            {
                int u = q.Dequeue();
                Console.Write(u + " ");
                for (int i = 0; i < n; i++)
                {
                    if (matrix[u, i] == 1 && !visited[i])
                    {
                        q.Enqueue(i);
                        visited[i] = true;
                    }
                }
            }
        }

        //Doc file chuyen thanh matrix
        public static int[,] docfile()
        {
            string path = "C:\\Users\\ASUS\\Downloads\\PHUOCANH\\Nam3\\TTDT\\bai1\\BFS.txt";
            string[] lines = File.ReadAllLines(path);

            int rows = lines.Length;//so dong
            int cols = lines[0].Split(' ').Length;//so cot

            int[,]matrix = new int[rows, cols];

            for (int i= 0; i < rows; i++)
            {
                string[] parts = lines[i].Trim().Split(new[] { ' ' }, StringSplitOptions.RemoveEmptyEntries);

                for (int j = 0; j < cols; j++)
                {
                    matrix[i, j] = int.Parse(parts[j]);
                }
            }
            return matrix;
        }

        public static void xuatmang(int[,] matrix)
        {
            int rows = matrix.GetLength(0);//so dong
            int cols = matrix.GetLength(1);//so cot
            //In lai ma tran de kt
            Console.WriteLine("Ma tran doc duoc: ");
            for (int i = 0; i < rows; i++)
            {
                for (int j = 0; j < cols; j++)
                {
                    Console.Write(matrix[i, j] + " ");
                }
                Console.WriteLine();
            }
        }

        static void Main(string[] args)
        {
            Console.OutputEncoding = Encoding.UTF8;

            Console.WriteLine("Hello, World!");
            int[,] matrix = docfile();

            int n = matrix.GetLength(0);
            xuatmang(matrix);
            Console.WriteLine("duong di tu dinh 0");
            BFS(0, matrix, n);
            Console.WriteLine();
            Console.WriteLine("duong di cua tat ca cac dinh");
            for (int i = 0; i < n; i++)
            {
                Console.WriteLine("duong di tu dinh " + i);
                BFS(i, matrix, n);
                Console.WriteLine();
            }
        }
    }
}