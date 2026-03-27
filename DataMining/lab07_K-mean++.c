// K-Means++ using Manhattan Distance

#include <stdio.h>
#include <stdlib.h>
#include <math.h>
#include <time.h>

#define MAX 100
#define FEATURES 2

float manhattan(float a[], float b[])
{
    float sum = 0;
    for (int i = 0; i < FEATURES; i++)
        sum += fabs(a[i] - b[i]);
    return sum;
}

int main()
{
    int n, k;
    float Data[MAX][FEATURES];
    float centroid[10][FEATURES];
    int cluster[MAX];
    float dist[MAX];

    srand(time(NULL));

    printf("Enter number of data points: ");
    scanf("%d", &n);

    printf("Enter number of clusters: ");
    scanf("%d", &k);

    printf("Enter data points:\n");
    for (int i = 0; i < n; i++)
        for (int j = 0; j < FEATURES; j++)
            scanf("%f", &Data[i][j]);

    int first = rand() % n;
    for (int j = 0; j < FEATURES; j++)
        centroid[0][j] = Data[first][j];

    for (int c = 1; c < k; c++)
    {
        float sum = 0;

        for (int i = 0; i < n; i++)
        {
            float minDist = 9999;

            for (int j = 0; j < c; j++)
            {
                float d = manhattan(Data[i], centroid[j]);
                if (d < minDist)
                    minDist = d;
            }

            dist[i] = minDist * minDist;
            sum += dist[i];
        }

        float r = ((float)rand() / RAND_MAX) * sum;
        float cumulative = 0;

        for (int i = 0; i < n; i++)
        {
            cumulative += dist[i];
            if (cumulative >= r)
            {
                for (int j = 0; j < FEATURES; j++)
                    centroid[c][j] = Data[i][j];
                break;
            }
        }
    }

    for (int iter = 0; iter < 5; iter++)
    {
        for (int i = 0; i < n; i++)
        {
            float minDist = 9999;

            for (int j = 0; j < k; j++)
            {
                float d = manhattan(Data[i], centroid[j]);
                if (d < minDist)
                {
                    minDist = d;
                    cluster[i] = j;
                }
            }
        }

        for (int j = 0; j < k; j++)
        {
            float sum[FEATURES] = {0};
            int count = 0;

            for (int i = 0; i < n; i++)
            {
                if (cluster[i] == j)
                {
                    for (int f = 0; f < FEATURES; f++)
                        sum[f] += Data[i][f];
                    count++;
                }
            }

            if (count > 0)
                for (int f = 0; f < FEATURES; f++)
                    centroid[j][f] = sum[f] / count;
        }
    }

    printf("\nFinal Clusters:\n");
    for (int i = 0; i < n; i++)
    {
        printf("Point (");
        for (int j = 0; j < FEATURES; j++)
            printf("%.2f ", Data[i][j]);
        printf(") -> Cluster %d\n", cluster[i]);
    }

    return 0;
}
