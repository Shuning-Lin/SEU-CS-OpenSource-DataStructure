#include<iostream>
#include<vector>
#include<limits>
#include<sstream>
#include<queue>
using namespace std;

int n,m;
vector<vector<bool>> explored;
const int dx[4]={-1,1,0,0};
const int dy[4]={0,0,-1,1};
class node
{
public:
    node(int a,int b,int c):x(a),y(b),step(c)
    {
        //empty body
    }
    int x;
    int y;
    int step;
};

int main()
{
    int T;cin>>T;
    for(int i=0;i<T;i++)
    {
        cin>>n>>m;
        explored.assign(n,vector<bool>(m,true));
        cin.ignore(numeric_limits<streamsize>::max(), '\n');
        vector<vector<char>> maze(n,vector<char>(m));
        int x,y;
        for(int i=0;i<n;i++)
        {
            string str;cin>>str;
            istringstream istr(str);
            for(int j=0;j<m;j++)
            {
                char temp;istr>>temp;
                maze[i][j]=temp;
                if(temp=='S')
                {
                    x=i;
                    y=j;
                }
            }
        }
        queue<node> q;
        explored[x][y]=false;
        q.push(node(x,y,0));
        bool flag=false;
        int step=-1;
        while(!q.empty() and !flag)
        {   
            int x=q.front().x;
            int y=q.front().y;
            int steps=q.front().step;
            q.pop();
            
            if(maze[x][y]=='G')
            {
                step=steps;
                flag=true;
                break;
            }

            for(int d=0;d<4;d++)
            {
                int nx=x+dx[d];
                int ny=y+dy[d];
                if(nx<0 or nx>=n or ny<0 or ny>=m)
                    continue;
                if(maze[nx][ny]=='#' or !explored[nx][ny])
                    continue;
                explored[nx][ny]=false;
                q.push(node(nx,ny,steps+1));
            }
        }
        cout<<step<<'\n';
    }
    return 0;
}