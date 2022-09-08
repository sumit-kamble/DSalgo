
// only exits on DAG (Direct Acyclic Graph)
// 
// any linear ordering of vertices
// there is edge between u & v
// u appears before v in their ordering

/*
5 -> 0 <- 4
|           |
>2 -> 3 -> 1<
*/

// Intution
// do dfs on all adj nodes of current then push it in stack

class solution{

private:
        void dfs(int node, int vis[], stack <int> &st, vector <int> adj[]){
        	vis[node] = 1;
        	for(auto it : adj[node]){
        		if(!vis(it)){
        			dfs(it, vis, st, adj);
        		}
        	}
        	st.push(node);
        }
    
public:
    	vector<int> toposort(int v, vector <int> adj[]){
    		int vis[v] = {0};
    		stack <int> st;
    		for (int i = 0; i < v; ++i){
    			if(!vis[i]){
    				dfs(i, vis, st, adj);
    			}
    		}

    		vector <int> ans;

    		while(!st.empty()){
    			ans.push_back(st.top());
    			st.pop();
    		}

    		return ans;
    	}
};

/*
 Time Complexity: O(V+E). 
    The above algorithm is simply DFS with an extra stack. So time complexity is the same as DFS which is.
 Auxiliary space: O(V). 
    The extra space is needed for the stack.
*/