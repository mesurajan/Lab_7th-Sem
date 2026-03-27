// WAP to implement K-Means Clustering using Euclidean Distance

#include <stdio.h>
#include <math.h>

#define MAX 100

int main()
{
    int n, k, i, j, cluster[MAX], iteration = 0;
    float x[MAX], y[MAX];
    float centroid_x[10], centroid_y[10];
    float old_centroid_x[10], old_centroid_y[10];
    float distance, min;

    printf("Enter number of data points: ");
    scanf("%d", &n);

    printf("Enter number of clusters: ");
    scanf("%d", &k);

    printf("Enter data points (x y):\n");
    for (i = 0; i < n; i++)
    {
        scanf("%f %f", &x[i], &y[i]);
    }

    // Initialize centroids (first k points)
    for (i = 0; i < k; i++)
    {
        centroid_x[i] = x[i];
        centroid_y[i] = y[i];
    }

    do
    {
        for (i = 0; i < k; i++)
        {
            old_centroid_x[i] = centroid_x[i];
            old_centroid_y[i] = centroid_y[i];
        }

        // Assign clusters
        for (i = 0; i < n; i++)
        {
            min = 9999;
            for (j = 0; j < k; j++)
            {
                distance = sqrt(pow(x[i] - centroid_x[j], 2) + pow(y[i] - centroid_y[j], 2));
                if (distance < min)
                {
                    min = distance;
                    cluster[i] = j;
                }
            }
        }

        // Recalculate centroids
        for (i = 0; i < k; i++)
        {
            float sum_x = 0, sum_y = 0;
            int count = 0;

            for (j = 0; j < n; j++)
            {
                if (cluster[j] == i)
                {
                    sum_x += x[j];
                    sum_y += y[j];
                    count++;
                }
            }

            if (count != 0)
            {
                centroid_x[i] = sum_x / count;
                centroid_y[i] = sum_y / count;
            }
        }

        iteration++;

    } while (iteration < 10);

    printf("\nFinal Clusters:\n");
    for (i = 0; i < n; i++)
    {
        printf("Point (%.2f, %.2f) -> Cluster %d\n", x[i], y[i], cluster[i]);
    }

    return 0;
}