
// Topo sort is only valid for DAGs
/*
    5->0<-4--
    |        | 
    >2->3->1<

    
    vertex   adjs
    0        {}
    1        {}
    2        {3}
    3        {1}
    4        {0, 1}
    5        {0, 2}

    Edges
    u   v
    2   3
    3   1
    4   0
    4   1
    5   0
    5   2

    ordering
    5 4 0 2 3 1
    4 5 2 3 1 0
*/

// require :
//      1) queue
//      2) indegree array

// Intution :
//     make a indegree array for vertices
//     put vertices having indegrees 0 in queue
//     take out front and reduce indegrees of its adjs vertices
//     pop out front
//     push vertices having 0 indegrees

class solution
{
public:
	vector <int> topobfs(int v, vector <int> adj[]){

		int indegrees[v] = {0};
		for(int i = 0; i < v; i++){
			for(auto it : adj[i]){
				indegrees[it]++;
			}
		}

		queue <int> q;
		for (int i = 0; i < v; ++i)
		{
            if(indegrees[i] == 0){
            	q.push(i);
            }
		}

		vector <int> topo;
		while(!q.empty()){
			int node = q.front();
			q.pop();
			topo.push_back(node);

			for(auto it : adj[node]){
				indegrees[it]--;
				if(indegrees[it] == 0){
					q.push(it);
				}
			}
		}
		return topo;
	}
	
};



