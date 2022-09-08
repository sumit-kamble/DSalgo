 
/*
  Intution :
  using toposort on DAG
  if size of topo sort == no. vertices
      cycle doesn't exit
  else 
      cycle there

  
*/
#include <bits/stdc++.h>
using namespace std;

 
class Solution {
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
    
    bool isCyclic(int v, vector<int> adj[]) {
        
        vector <int> topo = topobfs(v, adj);
        if(topo.size() == v){
            return false;
        }else{
            return true;
        }
    }
};

//{ Driver Code Starts.

int main() {

    int t;
    cin >> t;
    while (t--) {
        int V, E;
        cin >> V >> E;

        vector<int> adj[V];

        for (int i = 0; i < E; i++) {
            int u, v;
            cin >> u >> v;
            adj[u].push_back(v);
        }

        Solution obj;
        cout << obj.isCyclic(V, adj) << "\n";
    }

    return 0;
}

 