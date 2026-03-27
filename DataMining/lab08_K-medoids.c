#include <stdio.h>
#include <stdlib.h>
#include <math.h>

#define MAX 100
#define FEATURES 2

float manhattan(float a[], float b[])
{
    float sum = 0;
    for (int i = 0; i < FEATURES; i++)
    {
        sum += fabs(a[i] - b[i]);
    }
    return sum;
}

// Calculate total cost
float totalCost(float data[][FEATURES], float medoids[][FEATURES], int cluster[], int n, int k)
{
    float cost = 0;
    for (int i = 0; i < n; i++)
    {
        cost += manhattan(data[i], medoids[cluster[i]]);
    }
    return cost;
}

int main()
{
    int n, k;
    float data[MAX][FEATURES];
    float medoids[10][FEATURES];
    int cluster[MAX];

    printf("Enter number of data points: ");
    scanf("%d", &n);

    printf("Enter number of clusters: ");
    scanf("%d", &k);

    printf("Enter data points:\n");
    for (int i = 0; i < n; i++)
        for (int j = 0; j < FEATURES; j++)
            scanf("%f", &data[i][j]);

    // Step 1: Initialize medoids (first k points)
    for (int i = 0; i < k; i++)
        for (int j = 0; j < FEATURES; j++)
            medoids[i][j] = data[i][j];

    int changed = 1;

    while (changed)
    {
        changed = 0;

        // Assign clusters
        for (int i = 0; i < n; i++)
        {
            float minDist = 9999;
            for (int j = 0; j < k; j++)
            {
                float d = manhattan(data[i], medoids[j]);
                if (d < minDist)
                {
                    minDist = d;
                    cluster[i] = j;
                }
            }
        }

        float currentCost = totalCost(data, medoids, cluster, n, k);

        // Try swapping
        for (int i = 0; i < n; i++)
        {
            for (int j = 0; j < k; j++)
            {

                float oldMedoid[FEATURES];
                for (int f = 0; f < FEATURES; f++)
                    oldMedoid[f] = medoids[j][f];

                // swap
                for (int f = 0; f < FEATURES; f++)
                    medoids[j][f] = data[i][f];

                // reassign clusters
                for (int x = 0; x < n; x++)
                {
                    float minDist = 9999;
                    for (int y = 0; y < k; y++)
                    {
                        float d = manhattan(data[x], medoids[y]);
                        if (d < minDist)
                        {
                            minDist = d;
                            cluster[x] = y;
                        }
                    }
                }

                float newCost = totalCost(data, medoids, cluster, n, k);

                if (newCost < currentCost)
                {
                    currentCost = newCost;
                    changed = 1;
                }
                else
                {
                    // revert swap
                    for (int f = 0; f < FEATURES; f++)
                        medoids[j][f] = oldMedoid[f];
                }
            }
        }
    }

    printf("\nFinal Medoids:\n");
    for (int i = 0; i < k; i++)
    {
        printf("Medoid %d: (", i);
        for (int j = 0; j < FEATURES; j++)
            printf("%.2f ", medoids[i][j]);
        printf(")\n");
    }

    printf("\nCluster Assignment:\n");
    for (int i = 0; i < n; i++)
    {
        printf("Point %d -> Cluster %d\n", i, cluster[i]);
    }

    return 0;
}